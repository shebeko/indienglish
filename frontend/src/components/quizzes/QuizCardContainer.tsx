import { Box } from "@chakra-ui/react";
import type { ReactNode } from "react";

interface Props {
  children: ReactNode;
}

const QuizCardContainer = ({ children }: Props) => {
  return (
    <Box
      borderRadius="lg"
      overflow="hidden"
      transition="transform .15s ease-in"
      _hover={{
        transform: "scale(1.03)",
      }}
    >
      {children}
    </Box>
  );
};

export default QuizCardContainer;
