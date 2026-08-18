import React, { useState } from 'react';
import { sendChatbotQuestion } from '../services/api';

function Chatbot({ user }) {
  const [open, setOpen] = useState(false);
  const [messages, setMessages] = useState([
    {
      role: 'bot',
      text: 'Hello Commander! I can help with your rank, inventory, and visible soldiers. Ask me anything.',
    },
  ]);
  const [draft, setDraft] = useState('');
  const [loading, setLoading] = useState(false);

  const appendMessage = (message) => setMessages((current) => [...current, message]);

  const handleSend = async (event) => {
    event.preventDefault();
    const text = draft.trim();
    if (!text) {
      return;
    }

    appendMessage({ role: 'user', text });
    setDraft('');
    setLoading(true);

    try {
      const answer = await sendChatbotQuestion(user.username, user.password, text);
      appendMessage({ role: 'bot', text: answer });
    } catch (error) {
      appendMessage({ role: 'bot', text: 'Unable to connect to the chatbot API. Please try again later.' });
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="chatbot-float">
      {open && (
        <section className="chatbot-widget chatbot-panel-float">
          <div className="chatbot-header">
            <div>
              <h2>Command Chatbot</h2>
              <p>Ask about your account, inventory, or visible soldiers.</p>
            </div>
            <button
              type="button"
              className="chatbot-close"
              aria-label="Close chatbot"
              onClick={() => setOpen(false)}
            >
              ×
            </button>
          </div>

          <div className="chatbot-body">
            {messages.map((message, index) => (
              <div key={index} className={`chatbot-message ${message.role}`}>
                <span>{message.text}</span>
              </div>
            ))}
          </div>

          <form className="chatbot-input-row" onSubmit={handleSend}>
            <input
              value={draft}
              onChange={(e) => setDraft(e.target.value)}
              placeholder="Type a question..."
              aria-label="Chatbot input"
              disabled={loading}
            />
            <button type="submit" disabled={loading || !draft.trim()}>
              {loading ? '...' : 'Send'}
            </button>
          </form>
        </section>
      )}

      <button
        type="button"
        className="chatbot-fab"
        aria-label={open ? 'Close chatbot' : 'Open chatbot'}
        onClick={() => setOpen((current) => !current)}
      >
        {open ? '×' : '💬'}
      </button>
    </div>
  );
}

export default Chatbot;
