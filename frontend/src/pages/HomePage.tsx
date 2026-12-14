import CategoryList from "../components/selectors/categories/CategoryList";
import QuizFilterBar from "../components/selectors/QuizFilterBar";
import { Box, Grid, GridItem } from "@chakra-ui/react";
import QuizSetup from "../components/quiz-session/QuizSetup";
import AboutIndienglish from "../components/info/AboutIndienglish";

const HomePage = () => {
  return (
    <Box
      width="100%"
      maxWidth={{
        base: "100%",
        tablet: "616px",
        lg: "832px",
      }}
      marginX="auto"
      minWidth={0}
      paddingTop={2}
      paddingBottom={2}
    >
      <Grid
        templateColumns={{ base: "1fr", lg: "200px minmax(0, 1fr)" }}
        gap={4}
        minWidth={0}
      >
        <GridItem paddingX={5} hideBelow="lg">
          <CategoryList />
        </GridItem>

        <GridItem>
          <Grid
            templateRows="auto 1fr"
            templateColumns="minmax(0, 1fr)"
            gap={1}
          >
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
    </Box>
  );
};

export default HomePage;
