import dLevels from "../data/difficulty_levels";

export type DifficultyLevelInfo = (typeof dLevels)[number];

export const getLevelByName = (
  name: string | null,
): DifficultyLevelInfo | null =>
  dLevels.find((level) => level.name === name) ?? null;
