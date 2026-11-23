import { Box, HStack, Progress, Text } from "@chakra-ui/react";

interface Props {
  position: number;
  totalQuestions: number;
}

const QuizProgress = ({ position, totalQuestions }: Props) => {
  const value = (position / totalQuestions) * 100;

  return (
    <Box width="100%">
      <HStack gap={2} width="100%" justifyContent="center" paddingBottom={2}>
        <Text fontWeight="medium">Question {position}</Text>
        <Text color="fg.muted">
          ({position} / {totalQuestions})
        </Text>
      </HStack>

      <Progress.Root value={value} size="sm" colorPalette="blue">
        <Progress.Track>
          <Progress.Range />
        </Progress.Track>
      </Progress.Root>
    </Box>
  );
};

export default QuizProgress;
