export default function RulerBar() {
    return (
        <div className="relative mb-3 h-6 w-full overflow-hidden rounded-sm bg-[#1e1f20]">
            <div className="absolute inset-y-0 left-0 w-[72px] bg-[#131314]" />
            <div className="absolute inset-y-0 right-0 w-[72px] bg-[#131314]" />
            <div
                className="absolute inset-y-0 left-[72px] right-[72px] opacity-70"
                style={{
                    backgroundImage:
                        "repeating-linear-gradient(to right, #6b6f73 0 1px, transparent 1px 24px), repeating-linear-gradient(to right, #4a4d50 0 1px, transparent 1px 8px)",
                    backgroundSize: "100% 9px, 100% 5px",
                    backgroundPosition: "left bottom, left bottom",
                    backgroundRepeat: "repeat-x, repeat-x",
                }}
            />
            <div className="absolute bottom-0 left-[72px] h-2 w-2 -translate-x-1/2 rounded-sm bg-[#8ab4f8]" />
            <div className="absolute bottom-0 right-[72px] h-2 w-2 translate-x-1/2 rounded-sm bg-[#8ab4f8]" />
        </div>
    );
}