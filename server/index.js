import express from "express";

const app = express();
app.use(express.json({ limit: "20kb" }));

app.post("/chat", async (req, res) => {
  try {
    const message = typeof req.body?.message === "string" ? req.body.message.trim() : "";
    if (!message || message.length > 8000) {
      return res.status(400).json({ error: "Provide a message up to 8,000 characters." });
    }
    const apiKey = process.env.OPENAI_API_KEY;
    const model = process.env.OPENAI_MODEL;
    if (!apiKey || !model) {
      return res.status(500).json({ error: "Set OPENAI_API_KEY and OPENAI_MODEL on the server." });
    }

    const upstream = await fetch("https://api.openai.com/v1/responses", {
      method: "POST",
      headers: {
        "Authorization": `Bearer ${apiKey}`,
        "Content-Type": "application/json"
      },
      body: JSON.stringify({
        model,
        instructions: "You are the AI assistant inside Offline AirTV, an Android project by Amit Jha. Be clear and technically accurate. Do not claim the app can receive digital television without compatible tuner and demodulator hardware.",
        input: message,
        max_output_tokens: 800
      })
    });
    const data = await upstream.json();
    if (!upstream.ok) {
      return res.status(upstream.status).json({ error: data?.error?.message || "OpenAI API request failed." });
    }
    const reply = (data.output || [])
      .filter(item => item.type === "message")
      .flatMap(item => item.content || [])
      .filter(item => item.type === "output_text")
      .map(item => item.text)
      .join("\n");
    return res.json({ reply: reply || "No text response was returned." });
  } catch {
    return res.status(500).json({ error: "Unexpected server error." });
  }
});

const port = Number(process.env.PORT || 3000);
app.listen(port, () => console.log(`Offline AirTV chat backend listening on ${port}`));
