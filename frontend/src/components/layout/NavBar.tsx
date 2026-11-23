import { Box, HStack } from "@chakra-ui/react";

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
        <Box width={{ base: "178px", sm: "240px", md: "280px" }}>
          <IndieEnglishLogo width="100%" iconOnly={false} />
        </Box>
      </Link>
      <ColorModeSwitch />
    </HStack>
  );
};

export default NavBar;
