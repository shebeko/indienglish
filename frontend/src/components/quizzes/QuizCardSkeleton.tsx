import { Box, Card, Skeleton, SkeletonText } from "@chakra-ui/react";

const QuizCardSkeleton = () => {
  return (
    <Card.Root>
      <Box width="100%" aspectRatio="4 / 3" maxHeight="600px">
        <Skeleton width="100%" height="100%" />
      </Box>
      <Card.Body>
        <SkeletonText />
      </Card.Body>
    </Card.Root>
  );
};

export default QuizCardSkeleton;
