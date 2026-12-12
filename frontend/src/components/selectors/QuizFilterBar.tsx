import { Box, HStack, Grid } from "@chakra-ui/react";
import SourceSelector from "./SourceSelector";
import DifficultyLevelSelector from "./DifficultyLevelSelector";
import CategoriesDrawer from "./categories/CategoriesDrawer";

const QuizFilterBar = () => {
  return (
    <>
      {/* Mobile */}
      <Grid
        display={{ base: "grid", md: "none" }}
        gridTemplateColumns="max-content max-content"
        gap={2}
        alignItems="center"
      >
        <CategoriesDrawer placement="start" />
        <DifficultyLevelSelector />
      </Grid>

      <Box display={{ base: "block", md: "none" }} marginTop={2}>
        <SourceSelector />
      </Box>

      {/* Tablet, Desktop */}
      <HStack display={{ base: "none", md: "flex" }} gap={2}>
        <Box hideFrom="lg">
          <CategoriesDrawer placement="start" />
        </Box>
        <DifficultyLevelSelector />
        <SourceSelector />
      </HStack>
    </>
  );
};

export default QuizFilterBar;
