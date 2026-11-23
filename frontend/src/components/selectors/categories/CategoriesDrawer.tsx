import useRootCategories from "../../../hooks/categories/useRootCategories";
import { Button, CloseButton, Drawer, Portal } from "@chakra-ui/react";
import CategoryList from "./CategoryList";

interface Props {
  placement?: "start" | "end" | "top" | "bottom";
}

const CategoriesDrawer = ({ placement = "start" }: Props) => {
  const { isPending } = useRootCategories();

  return (
    <Drawer.Root placement={placement}>
      <Drawer.Trigger asChild>
        <Button variant="outline" disabled={isPending}>
          Categories
        </Button>
      </Drawer.Trigger>
      <Portal>
        <Drawer.Backdrop />
        <Drawer.Positioner>
          <Drawer.Content
            roundedTop={placement === "bottom" ? "l3" : undefined}
            roundedBottom={placement === "top" ? "l3" : undefined}
          >
            <Drawer.Body paddingTop={8}>
              <CategoryList />
            </Drawer.Body>
            <Drawer.Footer></Drawer.Footer>
            <Drawer.CloseTrigger asChild>
              <CloseButton />
            </Drawer.CloseTrigger>
          </Drawer.Content>
        </Drawer.Positioner>
      </Portal>
    </Drawer.Root>
  );
};

export default CategoriesDrawer;
