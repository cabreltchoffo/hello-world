<html>
  <head>
    <title>Options Trading</title>
    <style>
      body { font-family: Arial, sans-serif; margin: 40px; }
      .card { border: 1px solid #ddd; padding: 16px; border-radius: 8px; margin-bottom: 24px; }
      label { display: inline-block; width: 140px; }
      input, select { padding: 6px 8px; margin: 6px 0; }
      button { padding: 8px 12px; }
      pre { background: #f8f8f8; padding: 12px; border-radius: 6px; }
    </style>
    <script>
      async function priceOption() {
        const type = document.getElementById('type').value;
        const spot = document.getElementById('spot').value;
        const strike = document.getElementById('strike').value;
        const rate = document.getElementById('rate').value;
        const vol = document.getElementById('vol').value;
        const t = document.getElementById('t').value;
        const params = new URLSearchParams({ type, spot, strike, rate, vol, t });
        const resp = await fetch('api/pricing?' + params.toString());
        const data = await resp.json();
        document.getElementById('pricingResult').textContent = JSON.stringify(data, null, 2);
      }
      async function placeOrder() {
        const resp = await fetch('api/orders', { method: 'POST' });
        const data = await resp.json();
        document.getElementById('orderResult').textContent = JSON.stringify(data, null, 2);
      }
      async function loadPositions() {
        const resp = await fetch('api/positions');
        const data = await resp.json();
        document.getElementById('positionsResult').textContent = JSON.stringify(data, null, 2);
      }
    </script>
  </head>
  <body onload="loadPositions()">
    <h1>Stock Option Trading Platform</h1>

    <div class="card">
      <h3>Price an Option</h3>
      <div>
        <label>Type</label>
        <select id="type">
          <option value="call">CALL</option>
          <option value="put">PUT</option>
        </select>
      </div>
      <div><label>Spot price</label><input id="spot" type="number" step="any" value="100" /></div>
      <div><label>Strike price</label><input id="strike" type="number" step="any" value="100" /></div>
      <div><label>Risk-free rate</label><input id="rate" type="number" step="any" value="0.01" /></div>
      <div><label>Volatility (sigma)</label><input id="vol" type="number" step="any" value="0.2" /></div>
      <div><label>Time to expiry (years)</label><input id="t" type="number" step="any" value="1" /></div>
      <div><button onclick="priceOption()">Calculate</button></div>
      <pre id="pricingResult">{}</pre>
    </div>

    <div class="card">
      <h3>Place Order</h3>
      <button onclick="placeOrder()">Submit Example Order</button>
      <pre id="orderResult">{}</pre>
    </div>

    <div class="card">
      <h3>Positions</h3>
      <pre id="positionsResult">{}</pre>
    </div>
  </body>
</html>
