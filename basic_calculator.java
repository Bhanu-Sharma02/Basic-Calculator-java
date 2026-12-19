<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Basic Calculator</title>
  <!-- Tailwind CSS -->
  <script src="https://cdn.tailwindcss.com"></script>
  <!-- Google Fonts: Inter & JetBrains Mono -->
  <link rel="preconnect" href="https://fonts.googleapis.com" />
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin />
  <link
    href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&family=JetBrains+Mono:wght@400;500;600&display=swap"
    rel="stylesheet"
  />
  <script>
    tailwind.config = {
      theme: {
        extend: {
          fontFamily: {
            sans: ['Inter', 'sans-serif'],
            mono: ['JetBrains Mono', 'monospace'],
          },
          colors: {
            surface: '#0f172a',
          },
        },
      },
    };
  </script>
  <style>
    /* Smooth custom scrollbar for history panel */
    .history-scroll::-webkit-scrollbar {
      width: 5px;
    }
    .history-scroll::-webkit-scrollbar-track {
      background: transparent;
    }
    .history-scroll::-webkit-scrollbar-thumb {
      background: rgba(148, 163, 184, 0.25);
      border-radius: 9999px;
    }
    .history-scroll::-webkit-scrollbar-thumb:hover {
      background: rgba(148, 163, 184, 0.45);
    }

    /* Glassmorphic calculator card */
    .glass-card {
      background: rgba(15, 23, 42, 0.68);
      backdrop-filter: blur(22px);
      -webkit-backdrop-filter: blur(22px);
      border: 1px solid rgba(255, 255, 255, 0.08);
      box-shadow:
        0 25px 50px -12px rgba(0, 0, 0, 0.65),
        inset 0 1px 0 0 rgba(255, 255, 255, 0.08);
    }

    /* Button tactile press feedback */
    .calc-btn {
      transition: transform 0.1s ease, background-color 0.15s ease, box-shadow 0.15s ease, border-color 0.15s ease;
      user-select: none;
      -webkit-tap-highlight-color: transparent;
    }
    .calc-btn:active,
    .calc-btn.is-pressed {
      transform: scale(0.94);
    }

    /* Subtle ambient background glow */
    @keyframes floatSlow {
      0%, 100% { transform: translate(0, 0) scale(1); }
      50% { transform: translate(20px, -20px) scale(1.06); }
    }
    .glow-orb-1 {
      animation: floatSlow 12s ease-in-out infinite;
    }
    .glow-orb-2 {
      animation: floatSlow 15s ease-in-out infinite reverse;
    }
  </style>
</head>
<body class="min-h-screen bg-[#070b14] text-slate-100 font-sans antialiased flex items-center justify-center p-4 sm:p-6 relative overflow-x-hidden">

  <!-- Ambient Gradient Glow Background -->
  <div class="fixed inset-0 pointer-events-none overflow-hidden">
    <div class="glow-orb-1 absolute -top-32 -left-32 w-96 h-96 rounded-full bg-indigo-600/25 blur-[110px]"></div>
    <div class="glow-orb-2 absolute -bottom-32 -right-32 w-[28rem] h-[28rem] rounded-full bg-cyan-500/20 blur-[120px]"></div>
    <div class="absolute top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2 w-[36rem] h-[36rem] rounded-full bg-violet-600/10 blur-[130px]"></div>
  </div>

  <!-- Main App Container -->
  <main class="relative z-10 w-full max-w-4xl flex flex-col lg:flex-row items-center lg:items-stretch justify-center gap-5">

    <!-- Calculator Card -->
    <section
      class="glass-card w-full max-w-[390px] rounded-3xl p-5 sm:p-6 flex flex-col justify-between"
      aria-label="Basic Calculator"
    >
      <!-- Top Header Bar -->
      <header class="flex items-center justify-between mb-4">
        <div class="flex items-center gap-2.5">
          <div class="w-8 h-8 rounded-xl bg-gradient-to-br from-indigo-500 to-cyan-400 flex items-center justify-center shadow-lg shadow-indigo-500/25">
            <svg class="w-4 h-4 text-white" fill="none" stroke="currentColor" stroke-width="2.5" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" d="M4 7h16M4 12h16M4 17h10" />
            </svg>
          </div>
          <div>
            <h1 class="text-sm font-semibold tracking-tight text-white leading-none">Basic Calculator</h1>
            <p class="text-[11px] text-slate-400 mt-0.5 font-mono">basic_calculator.java</p>
          </div>
        </div>

        <!-- History Toggle Button -->
        <button
          id="historyToggleBtn"
          type="button"
          class="calc-btn flex items-center gap-1.5 px-3 py-1.5 rounded-xl text-xs font-medium text-slate-300 bg-white/5 hover:bg-white/10 border border-white/10"
          aria-expanded="false"
          aria-controls="historyPanel"
          title="Toggle calculation history"
        >
          <svg class="w-3.5 h-3.5 text-cyan-400" fill="none" stroke="currentColor" stroke-width="2" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
          </svg>
          <span>History</span>
          <span
            id="historyBadge"
            class="hidden min-w-[18px] h-[18px] px-1 rounded-full bg-indigo-500/30 text-indigo-200 text-[10px] font-semibold flex items-center justify-center"
          >0</span>
        </button>
      </header>

      <!-- Dual-Line Display -->
      <div
        class="rounded-2xl bg-slate-950/70 border border-white/5 p-4 sm:p-5 mb-5 flex flex-col justify-end min-h-[124px] shadow-inner overflow-hidden"
        role="region"
        aria-live="polite"
      >
        <!-- Top Expression / History Line -->
        <div
          id="expressionDisplay"
          class="text-right font-mono text-sm sm:text-base text-slate-400 min-h-[24px] truncate tracking-wide"
        ></div>

        <!-- Main Bold Result Line -->
        <div
          id="resultDisplay"
          class="text-right font-semibold text-4xl sm:text-[2.75rem] leading-tight tracking-tight text-white break-all transition-colors duration-150"
        >0</div>
      </div>

      <!-- Button Grid -->
      <div class="grid grid-cols-4 gap-3">
        <!-- Row 1: Function Keys -->
        <button
          type="button"
          data-action="clear"
          class="calc-btn h-14 sm:h-[60px] rounded-2xl bg-rose-500/15 hover:bg-rose-500/25 border border-rose-400/20 text-rose-300 font-semibold text-base sm:text-lg"
          aria-label="All Clear"
        >AC</button>

        <button
          type="button"
          data-action="backspace"
          class="calc-btn h-14 sm:h-[60px] rounded-2xl bg-slate-800/80 hover:bg-slate-700/80 border border-white/5 text-slate-200 flex items-center justify-center"
          aria-label="Backspace"
        >
          <svg class="w-5 h-5" fill="none" stroke="currentColor" stroke-width="2" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" d="M12 14l2-2m0 0l2-2m-2 2l-2-2m2 2l2 2M3 12l6.414-6.414a2 2 0 011.414-.586H19a2 2 0 012 2v10a2 2 0 01-2 2h-8.172a2 2 0 01-1.414-.586L3 12z" />
          </svg>
        </button>

        <button
          type="button"
          data-action="percent"
          class="calc-btn h-14 sm:h-[60px] rounded-2xl bg-slate-800/80 hover:bg-slate-700/80 border border-white/5 text-slate-200 font-semibold text-lg"
          aria-label="Percent"
        >%</button>

        <button
          type="button"
          data-operator="/"
          class="calc-btn op-btn h-14 sm:h-[60px] rounded-2xl bg-indigo-500/20 hover:bg-indigo-500/35 border border-indigo-400/25 text-indigo-300 font-semibold text-2xl"
          aria-label="Divide"
        >÷</button>

        <!-- Row 2 -->
        <button type="button" data-number="7" class="calc-btn h-14 sm:h-[60px] rounded-2xl bg-white/[0.06] hover:bg-white/[0.12] border border-white/[0.06] text-white font-medium text-xl">7</button>
        <button type="button" data-number="8" class="calc-btn h-14 sm:h-[60px] rounded-2xl bg-white/[0.06] hover:bg-white/[0.12] border border-white/[0.06] text-white font-medium text-xl">8</button>
        <button type="button" data-number="9" class="calc-btn h-14 sm:h-[60px] rounded-2xl bg-white/[0.06] hover:bg-white/[0.12] border border-white/[0.06] text-white font-medium text-xl">9</button>
        <button
          type="button"
          data-operator="*"
          class="calc-btn op-btn h-14 sm:h-[60px] rounded-2xl bg-indigo-500/20 hover:bg-indigo-500/35 border border-indigo-400/25 text-indigo-300 font-semibold text-2xl"
          aria-label="Multiply"
        >×</button>

        <!-- Row 3 -->
        <button type="button" data-number="4" class="calc-btn h-14 sm:h-[60px] rounded-2xl bg-white/[0.06] hover:bg-white/[0.12] border border-white/[0.06] text-white font-medium text-xl">4</button>
        <button type="button" data-number="5" class="calc-btn h-14 sm:h-[60px] rounded-2xl bg-white/[0.06] hover:bg-white/[0.12] border border-white/[0.06] text-white font-medium text-xl">5</button>
        <button type="button" data-number="6" class="calc-btn h-14 sm:h-[60px] rounded-2xl bg-white/[0.06] hover:bg-white/[0.12] border border-white/[0.06] text-white font-medium text-xl">6</button>
        <button
          type="button"
          data-operator="-"
          class="calc-btn op-btn h-14 sm:h-[60px] rounded-2xl bg-indigo-500/20 hover:bg-indigo-500/35 border border-indigo-400/25 text-indigo-300 font-semibold text-2xl"
          aria-label="Subtract"
        >−</button>

        <!-- Row 4 -->
        <button type="button" data-number="1" class="calc-btn h-14 sm:h-[60px] rounded-2xl bg-white/[0.06] hover:bg-white/[0.12] border border-white/[0.06] text-white font-medium text-xl">1</button>
        <button type="button" data-number="2" class="calc-btn h-14 sm:h-[60px] rounded-2xl bg-white/[0.06] hover:bg-white/[0.12] border border-white/[0.06] text-white font-medium text-xl">2</button>
        <button type="button" data-number="3" class="calc-btn h-14 sm:h-[60px] rounded-2xl bg-white/[0.06] hover:bg-white/[0.12] border border-white/[0.06] text-white font-medium text-xl">3</button>
        <button
          type="button"
          data-operator="+"
          class="calc-btn op-btn h-14 sm:h-[60px] rounded-2xl bg-indigo-500/20 hover:bg-indigo-500/35 border border-indigo-400/25 text-indigo-300 font-semibold text-2xl"
          aria-label="Add"
        >+</button>

        <!-- Row 5 -->
        <button
          type="button"
          data-action="sign"
          class="calc-btn h-14 sm:h-[60px] rounded-2xl bg-white/[0.06] hover:bg-white/[0.12] border border-white/[0.06] text-slate-200 font-medium text-lg"
          aria-label="Toggle Plus Minus"
        >+/−</button>
        <button type="button" data-number="0" class="calc-btn h-14 sm:h-[60px] rounded-2xl bg-white/[0.06] hover:bg-white/[0.12] border border-white/[0.06] text-white font-medium text-xl">0</button>
        <button
          type="button"
          data-action="decimal"
          class="calc-btn h-14 sm:h-[60px] rounded-2xl bg-white/[0.06] hover:bg-white/[0.12] border border-white/[0.06] text-white font-semibold text-2xl"
          aria-label="Decimal Point"
        >.</button>
        <button
          type="button"
          data-action="equals"
          class="calc-btn h-14 sm:h-[60px] rounded-2xl bg-gradient-to-br from-indigo-500 to-cyan-500 hover:from-indigo-400 hover:to-cyan-400 border border-white/20 text-white font-semibold text-2xl shadow-lg shadow-indigo-500/30"
          aria-label="Equals"
        >=</button>
      </div>

      <!-- Subtle Keyboard Shortcut Hint -->
      <footer class="mt-4 pt-3 border-t border-white/5 flex items-center justify-between text-[11px] text-slate-500">
        <span>Keyboard supported</span>
        <span class="font-mono">0-9 · + - * / · Enter · Esc</span>
      </footer>
    </section>

    <!-- Collapsible History Panel -->
    <aside
      id="historyPanel"
      class="hidden glass-card w-full max-w-[390px] lg:w-[290px] rounded-3xl p-5 flex-col max-h-[420px] lg:max-h-[580px]"
      aria-label="Calculation History"
    >
      <div class="flex items-center justify-between pb-3 mb-3 border-b border-white/10">
        <div class="flex items-center gap-2">
          <h2 class="text-sm font-semibold text-white">History</h2>
          <span class="text-[11px] text-slate-400">Click to reuse</span>
        </div>
        <button
          id="clearHistoryBtn"
          type="button"
          class="calc-btn text-xs font-medium text-rose-400 hover:text-rose-300 px-2 py-1 rounded-lg hover:bg-rose-500/10"
        >Clear</button>
      </div>

      <!-- History List -->
      <div id="historyList" class="history-scroll flex-1 overflow-y-auto space-y-2 pr-1">
        <div id="historyEmptyState" class="py-12 text-center text-slate-500 text-xs">
          <svg class="w-8 h-8 mx-auto mb-2 opacity-40" fill="none" stroke="currentColor" stroke-width="1.5" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
          </svg>
          No calculations yet.<br />Your recent results will appear here.
        </div>
      </div>
    </aside>

  </main>

  <script>
    /**
     * Basic Calculator State & Logic
     * Supports +, -, *, / with proper floating-point formatting and safe division by zero.
     */
    const state = {
      currentValue: '0',
      previousValue: null,
      operator: null,
      waitingForOperand: false,
      justEvaluated: false,
      hasError: false,
      expressionText: '',
      history: [],
    };

    // DOM References
    const resultDisplay = document.getElementById('resultDisplay');
    const expressionDisplay = document.getElementById('expressionDisplay');
    const historyPanel = document.getElementById('historyPanel');
    const historyToggleBtn = document.getElementById('historyToggleBtn');
    const historyBadge = document.getElementById('historyBadge');
    const historyList = document.getElementById('historyList');
    const historyEmptyState = document.getElementById('historyEmptyState');
    const clearHistoryBtn = document.getElementById('clearHistoryBtn');
    const operatorButtons = document.querySelectorAll('.op-btn');

    // Operator symbol mapping for clean display
    const SYMBOL_MAP = {
      '+': '+',
      '-': '−',
      '*': '×',
      '/': '÷',
    };

    /**
     * Formats numeric values to avoid ugly floating-point tails like 0.30000000000000004
     * and handles large numbers cleanly.
     */
    function formatNumber(num) {
      if (!Number.isFinite(num)) return 'Error';
      // Round away floating point noise up to 10 decimal places
      const rounded = Math.round((num + Number.EPSILON) * 1e10) / 1e10;
      const str = String(rounded);
      if (str.length > 13 && Math.abs(rounded) >= 1e12) {
        return rounded.toExponential(4);
      }
      return str;
    }

    /**
     * Adds commas to the integer part of a displayed number for readability.
     */
    function formatDisplayString(valueStr) {
      if (state.hasError) return valueStr;
      if (valueStr.includes('e')) return valueStr;
      const isNegative = valueStr.startsWith('-');
      const unsigned = isNegative ? valueStr.slice(1) : valueStr;
      const [intPart, decPart] = unsigned.split('.');
      const formattedInt = intPart.replace(/\B(?=(\d{3})+(?!\d))/g, ',');
      return `${isNegative ? '-' : ''}${formattedInt}${decPart !== undefined ? '.' + decPart : ''}`;
    }

    /**
     * Performs the arithmetic operation safely.
     * Fixes the original Java bug where division only ran if b > a.
     */
    function compute(a, b, op) {
      switch (op) {
        case '+':
          return a + b;
        case '-':
          return a - b;
        case '*':
          return a * b;
        case '/':
          if (b === 0) return { error: 'Cannot divide by zero' };
          return a / b;
        default:
          return b;
      }
    }

    /**
     * Updates the dual-line display and highlights the active operator button.
     */
    function updateDisplay() {
      const displayStr = formatDisplayString(state.currentValue);
      resultDisplay.textContent = displayStr;
      expressionDisplay.textContent = state.expressionText;

      // Adjust font size dynamically for long numbers or error messages
      resultDisplay.classList.remove('text-4xl', 'sm:text-[2.75rem]', 'text-3xl', 'text-2xl', 'text-xl', 'text-rose-400', 'text-white');
      if (state.hasError) {
        resultDisplay.classList.add('text-2xl', 'text-rose-400');
      } else {
        resultDisplay.classList.add('text-white');
        if (displayStr.length > 14) {
          resultDisplay.classList.add('text-2xl');
        } else if (displayStr.length > 10) {
          resultDisplay.classList.add('text-3xl');
        } else {
          resultDisplay.classList.add('text-4xl', 'sm:text-[2.75rem]');
        }
      }

      // Highlight active operator button
      operatorButtons.forEach((btn) => {
        const isActive = state.operator === btn.dataset.operator && state.waitingForOperand;
        btn.classList.toggle('bg-indigo-500', isActive);
        btn.classList.toggle('text-white', isActive);
        btn.classList.toggle('border-indigo-300/60', isActive);
        btn.classList.toggle('bg-indigo-500/20', !isActive);
        btn.classList.toggle('text-indigo-300', !isActive);
        btn.classList.toggle('border-indigo-400/25', !isActive);
      });
    }

    /**
     * Resets the calculator state completely (AC).
     */
    function clearAll() {
      state.currentValue = '0';
      state.previousValue = null;
      state.operator = null;
      state.waitingForOperand = false;
      state.justEvaluated = false;
      state.hasError = false;
      state.expressionText = '';
      updateDisplay();
    }

    /**
     * Inputs a digit (0-9).
     */
    function inputDigit(digit) {
      if (state.hasError || state.justEvaluated) {
        state.currentValue = digit;
        state.hasError = false;
        state.justEvaluated = false;
        if (state.operator === null) state.expressionText = '';
        state.waitingForOperand = false;
      } else if (state.waitingForOperand) {
        state.currentValue = digit;
        state.waitingForOperand = false;
      } else {
        if (state.currentValue.replace(/[-.]/g, '').length >= 14) return;
        state.currentValue = state.currentValue === '0' ? digit : state.currentValue + digit;
      }
      updateDisplay();
    }

    /**
     * Inputs a decimal point (.) safely.
     */
    function inputDecimal() {
      if (state.hasError || state.justEvaluated) {
        state.currentValue = '0.';
        state.hasError = false;
        state.justEvaluated = false;
        state.waitingForOperand = false;
        if (state.operator === null) state.expressionText = '';
      } else if (state.waitingForOperand) {
        state.currentValue = '0.';
        state.waitingForOperand = false;
      } else if (!state.currentValue.includes('.')) {
        state.currentValue += '.';
      }
      updateDisplay();
    }

    /**
     * Deletes the last entered character.
     */
    function backspace() {
      if (state.hasError) {
        clearAll();
        return;
      }
      if (state.waitingForOperand || state.justEvaluated) return;
      if (state.currentValue.length <= 1 || (state.currentValue.length === 2 && state.currentValue.startsWith('-'))) {
        state.currentValue = '0';
      } else {
        state.currentValue = state.currentValue.slice(0, -1);
      }
      updateDisplay();
    }

    /**
     * Toggles the sign (+/-) of the current value.
     */
    function toggleSign() {
      if (state.hasError || state.currentValue === '0') return;
      state.currentValue = state.currentValue.startsWith('-')
        ? state.currentValue.slice(1)
        : '-' + state.currentValue;
      updateDisplay();
    }

    /**
     * Converts the current value to a percentage (/100).
     */
    function applyPercent() {
      if (state.hasError) return;
      const value = parseFloat(state.currentValue);
      if (Number.isNaN(value)) return;
      state.currentValue = formatNumber(value / 100);
      updateDisplay();
    }

    /**
     * Handles operator selection (+, -, *, /).
     */
    function handleOperator(nextOp) {
      if (state.hasError) {
        clearAll();
        return;
      }

      const inputValue = parseFloat(state.currentValue);

      if (state.operator && !state.waitingForOperand) {
        const result = compute(state.previousValue, inputValue, state.operator);
        if (result && typeof result === 'object' && result.error) {
          state.currentValue = result.error;
          state.hasError = true;
          state.expressionText = `${formatDisplayString(String(state.previousValue))} ${SYMBOL_MAP[state.operator]} ${formatDisplayString(state.currentValue)}`;
          state.operator = null;
          state.previousValue = null;
          state.waitingForOperand = false;
          updateDisplay();
          return;
        }
        const formattedResult = formatNumber(result);
        state.currentValue = formattedResult;
        state.previousValue = parseFloat(formattedResult);
      } else {
        state.previousValue = inputValue;
      }

      state.operator = nextOp;
      state.waitingForOperand = true;
      state.justEvaluated = false;
      state.expressionText = `${formatDisplayString(String(state.previousValue))} ${SYMBOL_MAP[nextOp]}`;
      updateDisplay();
    }

    /**
     * Evaluates the current expression (=).
     */
    function evaluate() {
      if (state.hasError || state.operator === null || state.previousValue === null) return;

      const currentNum = parseFloat(state.currentValue);
      const expr = `${formatDisplayString(String(state.previousValue))} ${SYMBOL_MAP[state.operator]} ${formatDisplayString(String(currentNum))}`;
      const result = compute(state.previousValue, currentNum, state.operator);

      if (result && typeof result === 'object' && result.error) {
        state.expressionText = expr;
        state.currentValue = result.error;
        state.hasError = true;
        state.previousValue = null;
        state.operator = null;
        state.waitingForOperand = false;
        state.justEvaluated = true;
        updateDisplay();
        return;
      }

      const formattedResult = formatNumber(result);
      state.expressionText = `${expr} =`;
      state.currentValue = formattedResult;

      // Save to history
      addToHistory(expr, formattedResult);

      state.previousValue = null;
      state.operator = null;
      state.waitingForOperand = false;
      state.justEvaluated = true;
      updateDisplay();
    }

    /**
     * Adds a calculation to the history list and updates the badge.
     */
    function addToHistory(expression, result) {
      state.history.unshift({ expression, result });
      if (state.history.length > 25) state.history.pop();
      renderHistory();
    }

    /**
     * Renders the history panel items.
     */
    function renderHistory() {
      // Update badge count
      if (state.history.length > 0) {
        historyBadge.textContent = state.history.length;
        historyBadge.classList.remove('hidden');
      } else {
        historyBadge.classList.add('hidden');
      }

      // Clear existing items except empty state
      historyList.innerHTML = '';
      if (state.history.length === 0) {
        historyList.appendChild(historyEmptyState);
        return;
      }

      state.history.forEach((item) => {
        const btn = document.createElement('button');
        btn.type = 'button';
        btn.className =
          'calc-btn w-full text-right p-3 rounded-2xl bg-white/[0.04] hover:bg-white/[0.09] border border-white/5 hover:border-indigo-400/30 transition-all';
        btn.innerHTML = `
          <div class="text-xs font-mono text-slate-400 truncate">${item.expression}</div>
          <div class="text-lg font-semibold text-white mt-0.5">${formatDisplayString(item.result)}</div>
        `;
        btn.addEventListener('click', () => {
          state.currentValue = item.result;
          state.expressionText = `${item.expression} =`;
          state.hasError = false;
          state.justEvaluated = true;
          state.waitingForOperand = false;
          updateDisplay();
        });
        historyList.appendChild(btn);
      });
    }

    // Event Listeners for Buttons
    document.querySelectorAll('[data-number]').forEach((btn) => {
      btn.addEventListener('click', () => inputDigit(btn.dataset.number));
    });

    document.querySelectorAll('[data-operator]').forEach((btn) => {
      btn.addEventListener('click', () => handleOperator(btn.dataset.operator));
    });

    document.querySelectorAll('[data-action]').forEach((btn) => {
      btn.addEventListener('click', () => {
        const action = btn.dataset.action;
        if (action === 'clear') clearAll();
        if (action === 'backspace') backspace();
        if (action === 'decimal') inputDecimal();
        if (action === 'sign') toggleSign();
        if (action === 'percent') applyPercent();
        if (action === 'equals') evaluate();
      });
    });

    // Toggle History Panel
    historyToggleBtn.addEventListener('click', () => {
      const isHidden = historyPanel.classList.contains('hidden');
      historyPanel.classList.toggle('hidden', !isHidden);
      historyPanel.classList.toggle('flex', isHidden);
      historyToggleBtn.setAttribute('aria-expanded', String(isHidden));
    });

    // Clear History
    clearHistoryBtn.addEventListener('click', () => {
      state.history = [];
      renderHistory();
    });

    // Helper to visually pulse the matching button on keyboard press
    function flashButton(selector) {
      const el = document.querySelector(selector);
      if (!el) return;
      el.classList.add('is-pressed');
      setTimeout(() => el.classList.remove('is-pressed'), 120);
    }

    // Full Keyboard Support
    window.addEventListener('keydown', (e) => {
      const key = e.key;

      if (/^[0-9]$/.test(key)) {
        inputDigit(key);
        flashButton(`[data-number="${key}"]`);
      } else if (key === '.') {
        inputDecimal();
        flashButton('[data-action="decimal"]');
      } else if (['+', '-', '*', '/'].includes(key)) {
        e.preventDefault();
        handleOperator(key);
        flashButton(`[data-operator="${key}"]`);
      } else if (key === 'Enter' || key === '=') {
        e.preventDefault();
        evaluate();
        flashButton('[data-action="equals"]');
      } else if (key === 'Backspace') {
        e.preventDefault();
        backspace();
        flashButton('[data-action="backspace"]');
      } else if (key === 'Escape') {
        e.preventDefault();
        clearAll();
        flashButton('[data-action="clear"]');
      } else if (key === '%') {
        applyPercent();
        flashButton('[data-action="percent"]');
      }
    });

    // Initial render
    updateDisplay();
  </script>
</body>
</html>
