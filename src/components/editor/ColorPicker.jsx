import { Popover, PopoverContent, PopoverTrigger } from "@/components/ui/popover";

export default function ColorPicker({ label, icon, colors, onPick }) {
    return (
        <Popover>
            <PopoverTrigger asChild>
                <button
                    type="button"
                    aria-label={label}
                    title={label}
                    onMouseDown={(e) => e.preventDefault()}
                    className="grid h-8 w-8 shrink-0 place-items-center rounded text-[#c4c7c5] transition hover:bg-white/10 data-[state=open]:bg-[#3c4043]"
                >
                    {icon}
                </button>
            </PopoverTrigger>
            <PopoverContent align="start" className="w-auto border-[#3c4043] bg-[#282a2c] p-3">
                <div className="grid grid-cols-4 gap-2">
                    {colors.map((color) => (
                        <button
                            key={color}
                            type="button"
                            aria-label={color}
                            onClick={() => onPick(color)}
                            className="h-7 w-7 rounded border border-[#5f6368] transition hover:scale-110"
                            style={{ backgroundColor: color }}
                        />
                    ))}
                </div>
            </PopoverContent>
        </Popover>
    );
}