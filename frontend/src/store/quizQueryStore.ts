import { create } from "zustand";
import type DifficultyLevel from "../entities/DifficultyLevel";
import { mountStoreDevtool } from "simple-zustand-devtools";

interface QuizQuery {
  categoryIds: number[];
  sourceId?: number;
  level?: DifficultyLevel;
  yearMonth?: Date;
}

interface QuizQueryStore {
  quizQuery: QuizQuery;
  toggleCategoryId: (categoryId: number) => void;
  resetAll: () => void;
  setSourceId: (sourceId?: number) => void;
  setLevel: (level: DifficultyLevel | undefined) => void;
  setYearMonth: (yearMonth: Date) => void;
}

const useQuizQueryStore = create<QuizQueryStore>((set) => ({
  quizQuery: { categoryIds: [] },
  setSourceId: (sourceId?: number) =>
    set((store) => ({
      quizQuery: { ...store.quizQuery, sourceId, searchText: undefined },
    })),
  toggleCategoryId: (categoryId) =>
    set((store) => {
      const categoryIds = store.quizQuery.categoryIds;

      return {
        quizQuery: {
          ...store.quizQuery,
          categoryIds: categoryIds.includes(categoryId)
            ? categoryIds.filter((id) => id !== categoryId)
            : [...categoryIds, categoryId],
        },
      };
    }),
  resetAll: () =>
    set(() => ({
      quizQuery: {
        categoryIds: [],
      },
    })),
  setLevel: (level?: DifficultyLevel) =>
    set((store) => ({
      quizQuery: { ...store.quizQuery, level, searchText: undefined },
    })),
  setYearMonth: (yearMonth: Date) =>
    set(() => ({
      quizQuery: { categoryIds: [], yearMonth },
    })),
}));

if (process.env.NODE_ENV === "development")
  mountStoreDevtool("Quiz Query Store", useQuizQueryStore);

export default useQuizQueryStore;
