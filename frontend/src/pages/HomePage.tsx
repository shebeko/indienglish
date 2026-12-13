import CategoryList from "../components/selectors/categories/CategoryList";
import QuizFilterBar from "../components/selectors/QuizFilterBar";
import { Grid, GridItem } from "@chakra-ui/react";
import QuizSetup from "../components/quiz-session/QuizSetup";
import AboutIndienglish from "../components/info/AboutIndienglish";

const HomePage = () => {
  return (
    <Grid
      templateColumns={{ base: "1fr", lg: "200px 1fr" }}
      gap={4}
      minWidth={0}
    >
      <GridItem paddingX={5} hideBelow="lg">
        <CategoryList />
      </GridItem>

      <GridItem>
        <Grid templateRows="auto 1fr" gap={1}>
          <GridItem paddingX={5}>
            <QuizFilterBar />
          </GridItem>

          <GridItem paddingX={5}>
            <QuizSetup />
            <AboutIndienglish />
          </GridItem>
        </Grid>
      </GridItem>
    </Grid>
  );
};

export default HomePage;
