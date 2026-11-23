import QuizBrowserFilters from "../components/selectors/QuizBrowserFilters";
import QuizGrid from "../components/quizzes/QuizGrid";
import { Box } from "@chakra-ui/react";

const QuizBrowserPage = () => {
  return (
    <Box paddingY={{ base: 1, md: 2, lg: 3, xl: 4 }}>
      <Box paddingBottom={3} paddingX={5}>
        <QuizBrowserFilters />
      </Box>
      <QuizGrid />
    </Box>
  );
};

export default QuizBrowserPage;
