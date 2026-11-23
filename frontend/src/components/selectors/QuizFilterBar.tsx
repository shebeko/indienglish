import { Box, HStack } from "@chakra-ui/react";
import SourceSelector from "./SourceSelector";
import DifficultyLevelSelector from "./DifficultyLevelSelector";
import CategoriesDrawer from "./categories/CategoriesDrawer";

const QuizFilterBar = () => {
  return (
    <HStack gap={2} justifyContent="flex-start" flexWrap="wrap">
      <SourceSelector />
      <DifficultyLevelSelector />
      <Box hideFrom="lg">
        <CategoriesDrawer placement="start" />
      </Box>
    </HStack>
  );
};

export default QuizFilterBar;
