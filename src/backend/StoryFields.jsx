const inputClass =
  "w-full border-b border-[#3c4043] bg-transparent py-2 text-[15px] text-[#e3e3e3] outline-none transition focus:border-[#8ab4f8] placeholder:text-[#9aa0a6]";

const LANGUAGES = ["English", "Spanish", "French", "German", "Italian", "Portuguese", "Japanese", "Korean", "Chinese", "Arabic", "Hindi"];
const STORY_TYPES = ["Novel", "Novella", "Short Story", "Fanfiction", "Poetry", "Non-fiction"];

function Field({ label, required, children }) {
  return (
    <label className="block py-3">
      <span className="mb-1 block text-[13px] font-medium text-[#e3e3e3]">
        {label}
        {required && <span className="text-[#f28b82]">*</span>}
      </span>
      {children}
    </label>
  );
}

export default function StoryFields({ form, onChange }) {
  const set = (field) => (e) => onChange(field, e.target.value);

  return (
    <div className="divide-y divide-[#2f3033]">
      <Field label="Story Title" required>
        <input
          value={form.title}
          onChange={set("title")}
          placeholder="Default Title - Write Your Own"
          className={inputClass}
        />
      </Field>

      <Field label="Story Description" required>
        <input
          value={form.description}
          onChange={set("description")}
          placeholder="What is your story about?"
          className={inputClass}
        />
      </Field>

      <Field label="Language">
        <select value={form.language} onChange={set("language")} className={`${inputClass} appearance-none`}>
          {LANGUAGES.map((lang) => (
            <option key={lang} value={lang} className="bg-[#282a2c]">
              {lang}
            </option>
          ))}
        </select>
      </Field>

      <Field label="Story type" required>
        <select value={form.story_type} onChange={set("story_type")} className={`${inputClass} appearance-none`}>
          <option value="" className="bg-[#282a2c]">
            Choose a type
          </option>
          {STORY_TYPES.map((type) => (
            <option key={type} value={type} className="bg-[#282a2c]">
              {type}
            </option>
          ))}
        </select>
      </Field>

      <Field label="Tags" required>
        <input
          value={form.tags}
          onChange={set("tags")}
          placeholder="Add tags separated by commas"
          className={inputClass}
        />
      </Field>

      <Field label="Copyright">
        <input
          value={form.copyright}
          onChange={set("copyright")}
          placeholder="All Rights Reserved"
          className={inputClass}
        />
      </Field>
    </div>
  );
}