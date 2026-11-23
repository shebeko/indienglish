import axios, { type AxiosRequestConfig } from "axios";

const axiosInstance = axios.create({
  baseURL: "/api",
});

class APIClient<T> {
  endpoint: string;

  constructor(endpoint: string) {
    this.endpoint = endpoint;
  }

  getAll = (config: AxiosRequestConfig): Promise<T[]> => {
    return axiosInstance
      .get<T[]>(this.endpoint, config)
      .then((res) => res.data);
  };

  get = (id: number | string): Promise<T> => {
    return axiosInstance
      .get<T>(this.endpoint + "/" + id)
      .then((res) => res.data);
  };

  update = <TEntity extends { id: string | number }>(
    entity: TEntity,
  ): Promise<TEntity> => {
    return axiosInstance
      .put<TEntity>(this.endpoint + "/" + entity.id, entity)
      .then((res) => res.data);
  };

  fetch = <TResponse>(
    url: string,
    config?: AxiosRequestConfig,
  ): Promise<TResponse> => {
    return axiosInstance
      .get<TResponse>(this.endpoint + url, config)
      .then((res) => res.data);
  };

  post = <TRequest, TResponse>(
    data: TRequest,
    url?: string,
    config?: AxiosRequestConfig,
  ): Promise<TResponse> => {
    return axiosInstance
      .post<TResponse>(this.endpoint + (url ? url : ""), data, config)
      .then((res) => res.data);
  };

  patch = <TRequest, TResponse>(
    url: string,
    data: TRequest,
    config?: AxiosRequestConfig,
  ): Promise<TResponse> => {
    return axiosInstance
      .patch<TResponse>(this.endpoint + url, data, config)
      .then((res) => res.data);
  };
}

export default APIClient;
