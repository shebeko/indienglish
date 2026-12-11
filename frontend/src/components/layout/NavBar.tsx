import { HStack, Text } from "@chakra-ui/react";

import ColorModeSwitch from "../ui/ColorModeSwitch";
import IndieEnglishLogo from "../ui/IndieEnglishLogo";
import { Link } from "react-router-dom";

const NavBar = () => {
  return (
    <HStack
      paddingX={{ base: 1, md: 5 }}
      justifyContent="space-between"
      width="100%"
    >
      <Link to="/">
        <HStack gap={{ base: 4, sm: 5, md: 6, lg: 6, xl: 6 }}>
          <IndieEnglishLogo />
          <Text
            fontFamily="ahs, sans-serif"
            fontSize={{
              base: "3xl",
              sm: "3xl",
              md: "4xl",
              lg: "4xl",
              xl: "4xl",
            }}
            letterSpacing="0.06em"
          >
            Indienglish
          </Text>
        </HStack>
      </Link>
      <ColorModeSwitch />
    </HStack>
  );
};

export default NavBar;
