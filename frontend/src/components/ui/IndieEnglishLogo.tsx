interface Props {
  width?: string | number;
  iconOnly?: boolean;
}

const IndieEnglishLogo = ({ width = "220px", iconOnly }: Props) => {
  return (
    <svg
      xmlns="http://www.w3.org/2000/svg"
      viewBox={iconOnly ? "0 0 88 88" : "0 0 400 88"}
      width={iconOnly ? "44px" : width}
      role="img"
      aria-label="IndieEnglish"
      style={{ color: "var(--chakra-colors-fg)" }}
    >
      <rect x="2" y="2" width="84" height="84" rx="22" fill="currentColor" />

      <g fill="var(--chakra-colors-bg)">
        <rect x="19" y="20" width="11" height="48" rx="3" />
        <path d="M39 20h31v8a4 4 0 0 1-4 4H39z" />
        <path d="M39 39h27v7a4 4 0 0 1-4 4H39z" />
        <path d="M39 58h31v6a4 4 0 0 1-4 4H39z" />
      </g>

      {!iconOnly && (
        <text
          x="108"
          y="62"
          fill="currentColor"
          fontFamily="monospace"
          style={{
            fontFamily: "monospace",
            fontSize: "50px",
            fontWeight: 700,
            letterSpacing: "-2.2px",
          }}
        >
          Indienglish
        </text>
      )}
    </svg>
  );
};

export default IndieEnglishLogo;
