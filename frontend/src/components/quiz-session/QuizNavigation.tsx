import { Button, HStack, Icon } from "@chakra-ui/react";
import { LuFlag } from "react-icons/lu";

interface Props {
  onPrevious: () => void;
  onNext: () => void;
  onFinish: () => void;
  isFirstQuestion: boolean;
  isLastQuestion: boolean;
  isPending: boolean;
}

const QuizNavigation = ({
  onPrevious,
  onNext,
  onFinish,
  isFirstQuestion,
  isLastQuestion,
  isPending,
}: Props) => {
  return (
    <HStack justifyContent="space-between" width="100%">
      <Button
        hidden={isFirstQuestion}
        variant="outline"
        onClick={onPrevious}
        disabled={isFirstQuestion || isPending}
        _hover={{ background: "blue.600", fontWeight: "bold" }}
      >
        Previous
      </Button>

      {isLastQuestion ? (
        <Button
          marginLeft="auto"
          colorPalette="blue"
          variant="solid"
          onClick={onFinish}
          disabled={isPending}
        >
          <Icon as={LuFlag} />
          Finish
        </Button>
      ) : (
        <Button
          variant="outline"
          marginLeft="auto"
          onClick={onNext}
          disabled={isPending}
          _hover={{ background: "blue.600", fontWeight: "bold" }}
        >
          Next
        </Button>
      )}
    </HStack>
  );
};

export default QuizNavigation;
