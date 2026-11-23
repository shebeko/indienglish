import { statusColorMap } from "../../entities/Status";
import type QuizCardDto from "../../dto/quiz/QuizCardDto";
import { Box, Card, HStack, Heading, Image } from "@chakra-ui/react";
import { Link } from "react-router-dom";

interface Props {
  quiz: QuizCardDto;
}

const QuizCard = ({ quiz }: Props) => {
  return (
    <Link to={`/quizzes/${quiz.id}`} style={{ display: "block" }}>
      <Card.Root>
        <Box
          width="100%"
          aspectRatio="4 / 3"
          maxHeight="600px"
          overflow="hidden"
          borderRadius="lg"
        >
          <Image
            src={quiz.pictureUrl}
            width="100%"
            height="100%"
            objectFit="contain"
          />
        </Box>

        <Card.Body>
          <HStack gap={3} marginBottom={3}>
            <Heading fontSize="2xl"> {quiz.id}</Heading>
            <Heading fontSize="xl" color={statusColorMap[quiz.status]}>
              {quiz.status}
            </Heading>
          </HStack>
        </Card.Body>
      </Card.Root>
    </Link>
  );
};

export default QuizCard;
