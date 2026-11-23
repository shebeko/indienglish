import { create } from "zustand";
import type { Status } from "../entities/Status";

interface EditorQuery {
  searchText?: string;
  status?: Status;
}

interface EditorQueryStore {
  editorQuery: EditorQuery;
  setStatus: (status?: Status) => void;
  setSearchText: (searchText: string) => void;
}

const useEditorQueryStore = create<EditorQueryStore>((set) => ({
  editorQuery: {},
  setStatus: (status?: Status) =>
    set((store) => ({
      editorQuery: { ...store.editorQuery, status, searchText: undefined },
    })),
  setSearchText: (searchText: string) =>
    set(() => ({
      editorQuery: { searchText },
    })),
}));

export default useEditorQueryStore;
