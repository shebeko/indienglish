import { createSystem, defaultConfig, defineConfig } from "@chakra-ui/react";

const config = defineConfig({
  theme: {
    breakpoints: {
      tablet: "640px",
    },
  },
});

export const system = createSystem(defaultConfig, config);
