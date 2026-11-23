import { getLevelByName } from "../../services/util-service";
import { Badge, HStack, Text } from "@chakra-ui/react";
import DifficultyIcon from "./DifficultyIcon";

interface Props {
  lvl: string | null;
  colorPalette?: string;
  fontWeight?: string;
  gap?: number;
  variant?: "badge" | "text";
}

const DifficultyBadge = ({
  lvl,
  colorPalette,
  gap = 2,
  variant = "badge",
  fontWeight,
}: Props) => {
  const level = getLevelByName(lvl);

  return (
    <HStack gap={gap}>
      {level && <DifficultyIcon level={level.numericCode} />}
      {variant === "badge" ? (
        <Badge colorPalette={colorPalette}>{level?.alias ?? "Any"}</Badge>
      ) : (
        <Text fontWeight={fontWeight}>{level?.alias ?? "Any"}</Text>
      )}
    </HStack>
  );
};

export default DifficultyBadge;
