import { Box, HStack, Grid } from "@chakra-ui/react";
import SourceSelector from "./SourceSelector";
import DifficultyLevelSelector from "./DifficultyLevelSelector";
import CategoriesDrawer from "./categories/CategoriesDrawer";

const QuizFilterBar = () => {
  return (
    <>
      {/* Mobile */}
      <Grid
        display={{ base: "grid", tablet: "none" }}
        gridTemplateColumns="max-content max-content"
        gap={1}
        alignItems="center"
      >
        <CategoriesDrawer placement="start" />
        <DifficultyLevelSelector />
      </Grid>

      <Box display={{ base: "block", tablet: "none" }} marginTop={1}>
        <SourceSelector />
      </Box>

      {/* Tablet, Desktop */}
      <HStack display={{ base: "none", tablet: "flex" }} gap={1}>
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
