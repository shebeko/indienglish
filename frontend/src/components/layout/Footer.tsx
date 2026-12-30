import { Box, Text } from "@chakra-ui/react";
import { Link } from "react-router-dom";

const Footer = () => {
  return (
    <Box
      paddingTop={{ base: 1, tablet: 3 }}
      paddingBottom={3}
      textAlign="center"
    >
      <Text fontSize={{ base: "xs", md: "sm", lg: "md" }} color="fg.muted">
        © 2027 · Created by{" "}
        <Link
          to="https://github.com/shebeko/indienglish"
          target="_blank"
          rel="noopener noreferrer"
        >
          <Text as="span" color="fg">
            shebeko
          </Text>
        </Link>
      </Text>
    </Box>
  );
};

export default Footer;
