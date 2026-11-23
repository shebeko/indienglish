import { HStack, Switch } from "@chakra-ui/react";
import { useColorMode } from "./color-mode";

const ColorModeSwitch = () => {
  const { colorMode, setColorMode } = useColorMode();

  return (
    <HStack>
      <Switch.Root
        colorPalette="blue"
        checked={colorMode === "dark"}
        onCheckedChange={(details) =>
          setColorMode(details.checked ? "dark" : "light")
        }
      >
        <Switch.HiddenInput />
        <Switch.Control>
          <Switch.Thumb />
        </Switch.Control>
        <Switch.Label whiteSpace="nowrap">Dark mode</Switch.Label>
      </Switch.Root>
    </HStack>
  );
};

export default ColorModeSwitch;
