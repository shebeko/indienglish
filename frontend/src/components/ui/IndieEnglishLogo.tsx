const IndieEnglishLogo = () => {
  return (
    <svg
      xmlns="http://www.w3.org/2000/svg"
      viewBox="0 0 88 88"
      width="44px"
      style={{ color: "var(--chakra-colors-fg)", flexShrink: 0 }}
    >
      <rect x="2" y="2" width="84" height="84" rx="22" fill="currentColor" />

      <g fill="var(--chakra-colors-bg)">
        <rect x="19" y="20" width="11" height="48" rx="3" />
        <path d="M39 20h31v8a4 4 0 0 1-4 4H39z" />
        <path d="M39 39h27v7a4 4 0 0 1-4 4H39z" />
        <path d="M39 58h31v6a4 4 0 0 1-4 4H39z" />
      </g>
    </svg>
  );
};

export default IndieEnglishLogo;
