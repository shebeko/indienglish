import { Outlet } from "react-router-dom";
import Header from "./Header";
import { Box, Flex } from "@chakra-ui/react";
import Footer from "./Footer";

const Layout = () => {
  return (
    <Flex minHeight="100dvh" direction="column">
      <Header />
      <Box flex="1" width="100%">
        <Outlet />
      </Box>
      <Footer />
    </Flex>
  );
};

export default Layout;
