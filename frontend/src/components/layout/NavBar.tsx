import { Box, HStack, Text } from "@chakra-ui/react";

import ColorModeSwitch from "../ui/ColorModeSwitch";
import IndieEnglishLogo from "../ui/IndieEnglishLogo";
import { Link } from "react-router-dom";

const NavBar = () => {
  return (
    <Box
      width="100%"
      maxWidth={{
        base: "100%",
        tablet: "616px",
        lg: "832px",
      }}
      marginX="auto"
      paddingX={{ base: 0 }}
    >
      <HStack
        paddingLeft={{ base: "2px", md: 5 }}
        paddingRight={{ base: 1, md: 5 }}
        justifyContent="space-between"
        width="100%"
      >
        <Link to="/">
          <HStack gap={{ base: 2, sm: 5 }}>
            <IndieEnglishLogo />
            <Text
              fontFamily="ahs, sans-serif"
              fontSize={{
                base: "3xl",
                tablet: "4xl",
              }}
              letterSpacing="0.06em"
            >
              Indienglish
            </Text>
          </HStack>
        </Link>
        <ColorModeSwitch />
      </HStack>
    </Box>
  );
};

export default NavBar;
