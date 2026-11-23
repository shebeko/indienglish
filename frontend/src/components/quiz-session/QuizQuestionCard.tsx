import type { QuizSessionQuestion } from "../../entities/QuizSessionQuestion";
import {
  Box,
  Card,
  Grid,
  GridItem,
  Image,
  Stack,
  Text,
} from "@chakra-ui/react";
import QuizAnswerOptions from "./QuizAnswerOptions";
import QuizQuestionMetadata, {
  type QuizMetadata,
} from "./QuizQuestionMetadata";

interface Props {
  question: QuizSessionQuestion;
  selectedOptions: string[];
  onOptionsChange?: (options: string[]) => void;
  mode?: "interactive" | "review";
  questionNumber?: number;
  correctOptions?: string[];
  metadata?: QuizMetadata;
}

const QuizQuestionCard = ({
  question,
  selectedOptions,
  onOptionsChange,
  mode = "interactive",
  questionNumber,
  correctOptions = [],
  metadata,
}: Props) => {
  return (
    <Card.Root>
      <Card.Body>
        <Grid
          templateColumns={{
            base: "1fr",
            xl: "1.4fr 1fr",
          }}
          gap={2}
          alignItems="center"
        >
          {question.pictureUrl && (
            <GridItem>
              <Box
                width="100%"
                aspectRatio="4 / 3"
                maxHeight="600px"
                overflow="hidden"
                borderRadius="lg"
              >
                <Image
                  src={question.pictureUrl}
                  alt="Question illustration"
                  width="100%"
                  height="100%"
                  objectFit="contain"
                />
              </Box>
            </GridItem>
          )}

          <GridItem>
            <Stack gap={4}>
              {mode === "review" && questionNumber !== undefined && (
                <Text
                  paddingTop="16px"
                  fontSize={{ base: "sm", md: "md", lg: "lg", xl: "lg" }}
                  color="fg.muted"
                  fontWeight="medium"
                >
                  Question {questionNumber}
                </Text>
              )}
              <Text
                fontSize={{ base: "md", md: "xl", lg: "2xl" }}
                fontWeight="semibold"
              >
                {question.question}
              </Text>

              {mode === "interactive" ? (
                <QuizAnswerOptions
                  options={question.options}
                  multipleChoice={question.multipleChoice}
                  selectedOptions={selectedOptions}
                  mode="interactive"
                  onChange={onOptionsChange ?? (() => {})}
                />
              ) : (
                <>
                  <QuizAnswerOptions
                    options={question.options}
                    multipleChoice={question.multipleChoice}
                    selectedOptions={selectedOptions}
                    mode="review"
                    correctOptions={correctOptions ?? []}
                  />
                  {metadata && <QuizQuestionMetadata metadata={metadata} />}
                </>
              )}
            </Stack>
          </GridItem>
        </Grid>
      </Card.Body>
    </Card.Root>
  );
};

export default QuizQuestionCard;
