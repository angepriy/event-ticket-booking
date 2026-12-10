

import axios from "axios";

const API = axios.create({
  baseURL: "http://localhost:8080",
});

export const getEvents = async (
  page = 0,
  size = 5,
  name = "",
  place = ""
) => {
  const response = await API.get("/events", {
    params: {
      page,
      size,
      name: name || undefined,
      place: place || undefined,
      sortBy: "eventDate",
      sortDir: "asc",
    },
  });

  return response.data;
};

export const getEventById = async (id) => {
  const response = await API.get(`/events/${id}`);
  return response.data;
};
