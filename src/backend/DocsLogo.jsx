export default function DocsLogo({ className = "h-7 w-7" }) {
    return (
        <svg viewBox="0 0 24 24" className={className} aria-hidden="true">
            <path d="M5.5 2.5h8L19 8v13.5H5.5z" fill="#4285f4" />
            <path d="M13.5 2.5 19 8h-5.5z" fill="#a8c7fa" />
            <g stroke="#ffffff" strokeWidth="1.1" strokeLinecap="round" opacity="0.95">
                <path d="M8.4 11h7.2M8.4 14h7.2M8.4 17h4.6" />
            </g>
        </svg>
    );
}