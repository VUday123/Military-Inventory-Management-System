import axios from 'axios';

const API_BASE_URL = 'http://localhost:8081/api';

const client = axios.create({
  baseURL: '/api'
});

client.interceptors.request.use((config) => {
  const savedUser = localStorage.getItem('military-user');
  if (!savedUser) {
    return config;
  }

  try {
    const parsedUser = JSON.parse(savedUser);
    if (parsedUser?.username && parsedUser?.password) {
      config.auth = {
        username: parsedUser.username,
        password: parsedUser.password
      };
    }
  } catch (error) {
    localStorage.removeItem('military-user');
  }

  return config;
});

export async function loginAndFetchVisibleAccounts(username, password) {
  const response = await client.post('/auth/login', { username, password });
  return response.data || {};
}

export async function sendChatbotQuestion(username, password, question) {
  const response = await client.post('/chatbot', { question }, {
    auth: {
      username,
      password
    }
  });

  return response.data?.answer || 'No answer available.';
}

// Soldiers API
export const getSoldiers = () => axios.get(`${API_BASE_URL}/soldiers`);
export const getSoldierById = (id) => axios.get(`${API_BASE_URL}/soldiers/${id}`);
export const createSoldier = (soldier) => axios.post(`${API_BASE_URL}/soldiers`, soldier);

// Equipment API
export const getEquipmentBySoldier = (soldierId) =>
  axios.get(`${API_BASE_URL}/equipment/soldier/${soldierId}`);

export const getWeaponsBySoldier = (soldierId) =>
  axios.get(`${API_BASE_URL}/equipment/weapons/soldier/${soldierId}`);

export const getGrenadesBySoldier = (soldierId) =>
  axios.get(`${API_BASE_URL}/equipment/grenades/soldier/${soldierId}`);

export const getVestsBySoldier = (soldierId) =>
  axios.get(`${API_BASE_URL}/equipment/vests/soldier/${soldierId}`);

export const getMedicalKitsBySoldier = (soldierId) =>
  axios.get(`${API_BASE_URL}/equipment/medical-kits/soldier/${soldierId}`);

export const addWeapon = (weapon) => axios.post(`${API_BASE_URL}/equipment/weapons`, weapon);
export const addGrenade = (grenade) => axios.post(`${API_BASE_URL}/equipment/grenades`, grenade);
export const addVest = (vest) => axios.post(`${API_BASE_URL}/equipment/vests`, vest);
export const addMedicalKit = (medicalKit) => axios.post(`${API_BASE_URL}/equipment/medical-kits`, medicalKit);

// Ranked soldier accounts
export const getMyRankedAccount = async () => {
  const saved = localStorage.getItem('military-user');
  if (!saved) {
    return null;
  }
  try {
    const parsed = JSON.parse(saved);
    const username = parsed.username;
    const password = parsed.password;
    if (!username || !password) return null;
    // Try using the app client (which attaches auth from localStorage) first,
    // then fall back to direct axios with explicit basic auth.
    try {
      const resp = await client.get('/ranked-soldiers/me');
      return resp.data;
    } catch (e) {
      const response = await axios.get(`${API_BASE_URL}/ranked-soldiers/me`, {
        auth: { username, password }
      });
      return response.data;
    }
  } catch (err) {
    return null;
  }
};

export const getVisibleRankedAccounts = async () => {
  const saved = localStorage.getItem('military-user');
  const parsed = saved ? JSON.parse(saved) : null;
  const auth = parsed?.username && parsed?.password ? { auth: { username: parsed.username, password: parsed.password } } : {};
  return axios.get(`${API_BASE_URL}/ranked-soldiers`, auth);
};

export const setRankedInventory = (username, inventory) => {
  const saved = localStorage.getItem('military-user');
  const parsed = saved ? JSON.parse(saved) : null;
  const auth = parsed?.username && parsed?.password ? { auth: { username: parsed.username, password: parsed.password } } : {};
  return axios.put(`${API_BASE_URL}/ranked-soldiers/${encodeURIComponent(username)}/inventory`, { inventory }, auth);
};

export const addRankedInventoryItem = (username, item) => {
  const saved = localStorage.getItem('military-user');
  const parsed = saved ? JSON.parse(saved) : null;
  const auth = parsed?.username && parsed?.password ? { auth: { username: parsed.username, password: parsed.password } } : {};
  return axios.post(`${API_BASE_URL}/ranked-soldiers/${encodeURIComponent(username)}/inventory/add`, { item }, auth);
};

export const removeRankedInventoryItem = (username, item) => {
  const saved = localStorage.getItem('military-user');
  const parsed = saved ? JSON.parse(saved) : null;
  const auth = parsed?.username && parsed?.password ? { auth: { username: parsed.username, password: parsed.password } } : {};
  return axios.post(`${API_BASE_URL}/ranked-soldiers/${encodeURIComponent(username)}/inventory/remove`, { item }, auth);
};
