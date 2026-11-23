import CategoryList from "../components/selectors/categories/CategoryList";
import QuizFilterBar from "../components/selectors/QuizFilterBar";
import { Grid, GridItem } from "@chakra-ui/react";
import QuizSetup from "../components/quiz-session/QuizSetup";

const HomePage = () => {
  return (
    <Grid templateColumns={{ base: "1fr", lg: "200px 1fr" }} gap={4}>
      <GridItem paddingX={5} hideBelow="lg">
        <CategoryList />
      </GridItem>

      <GridItem>
        <Grid templateRows="auto 1fr" gap={4}>
          <GridItem paddingX={5}>
            <QuizFilterBar />
          </GridItem>

          <GridItem paddingX={5}>
            <QuizSetup />
          </GridItem>
        </Grid>
      </GridItem>
    </Grid>
  );
};

export default HomePage;
