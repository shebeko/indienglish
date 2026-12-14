"use client";

import { ChakraProvider } from "@chakra-ui/react";
import { ColorModeProvider, type ColorModeProviderProps } from "./color-mode";
import { system } from "../../theme";
import FaviconTheme from "./FaviconTheme";

export function Provider(props: ColorModeProviderProps) {
  return (
    <ChakraProvider value={system}>
      <ColorModeProvider {...props} defaultTheme="dark">
        <FaviconTheme />
        {props.children}
      </ColorModeProvider>
    </ChakraProvider>
  );
}
