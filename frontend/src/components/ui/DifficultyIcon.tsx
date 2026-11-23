import { Box, HStack } from "@chakra-ui/react";

interface Props {
  level: number;
}

const difficultyColors = {
  1: "blue.300",
  2: "blue.500",
  3: "purple.500",
  4: "purple.700",
};

const DifficultyIcon = ({ level }: Props) => {
  return (
    <HStack gap="2px" align="end" height="18px">
      {[1, 2, 3, 4].map((bar) => (
        <Box
          key={bar}
          width="4px"
          height={`${bar * 4}px`}
          borderRadius="xs"
          bg={
            bar <= level
              ? difficultyColors[level as keyof typeof difficultyColors]
              : "gray.200"
          }
        />
      ))}
    </HStack>
  );
};

export default DifficultyIcon;
