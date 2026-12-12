import useRootCategories from "../../../hooks/categories/useRootCategories";
import { Button, CloseButton, Drawer, Portal, Text } from "@chakra-ui/react";
import CategoryList from "./CategoryList";
import { LuList } from "react-icons/lu";
import useQuizQueryStore from "../../../store/quizQueryStore";

interface Props {
  placement?: "start" | "end" | "top" | "bottom";
}

const CategoriesDrawer = ({ placement = "start" }: Props) => {
  const { isPending } = useRootCategories();
  const selectedCategoryIds = useQuizQueryStore((s) => s.quizQuery.categoryIds);
  const selectedCategoriesNumber = selectedCategoryIds.length;

  return (
    <Drawer.Root placement={placement}>
      <Drawer.Trigger asChild>
        <Button variant="outline" disabled={isPending}>
          <LuList />
          Categories
          {selectedCategoriesNumber !== 0 && (
            <Text>({selectedCategoriesNumber})</Text>
          )}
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
            <Drawer.Footer>
              <Drawer.ActionTrigger asChild>
                <Button variant="outline">Done</Button>
              </Drawer.ActionTrigger>
            </Drawer.Footer>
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
