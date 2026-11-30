# Local Kubernetes Deployment

This directory contains Kubernetes manifests for running Indienglish locally on a Minikube cluster.

## Prerequisites

- Docker (Docker Desktop on Windows/macOS or Docker Engine on Linux)
- Minikube
- kubectl
- PostgreSQL custom-format dump file (`.dump`) containing demo quiz data

## 1. Start Minikube

Start the local cluster using the `indienglish-local` profile:

```bash
minikube start --profile=indienglish-local --driver=docker
```

Select the profile:

```bash
minikube profile indienglish-local
```

Create the application namespace:

```bash
kubectl create namespace indienglish
```

If the namespace already exists, this command is not necessary.

## 2. Load Docker Images

Build the frontend and backend images using Docker Compose or the corresponding Dockerfiles.

Load the images into Minikube:

```bash
minikube image load indienglish-frontend:latest
minikube image load indienglish-backend:latest
```

The Kubernetes Deployments use locally available images with `imagePullPolicy: IfNotPresent`.

## 3. Create Kubernetes Secrets

Secrets are created directly in the cluster and are not stored in Git.

Create the PostgreSQL Secret:

```bash
kubectl create secret generic postgres-secret \
  --namespace indienglish \
  --from-literal=POSTGRES_PASSWORD='<postgres-password>'
```

Create the backend Secret:

```bash
kubectl create secret generic quiz-backend-secret \
  --namespace indienglish \
  --from-literal=DB_PASSWORD='<database-password>'
```

Replace the placeholders with the appropriate passwords.

## 4. Deploy PostgreSQL

Apply the PostgreSQL manifests:

```bash
kubectl apply -f postgres/
```

The PostgreSQL StatefulSet uses a PersistentVolumeClaim created through `volumeClaimTemplates`.

Wait until PostgreSQL is ready:

```bash
kubectl rollout status sts/postgres -n indienglish
```

Check the persistent volume claim:

```bash
kubectl get pvc -n indienglish
```

The persistent volume stores database files independently of the PostgreSQL Pod lifecycle.

## 5. Deploy Backend

Apply the backend manifest:

```bash
kubectl apply -f backend/
```

Wait for the Deployment to become ready:

```bash
kubectl rollout status deployment/indienglish-backend -n indienglish
```

## 6. Restore Demo Quiz Data

The database schema is created and updated automatically by Flyway when the backend starts.

After PostgreSQL is ready and the backend has successfully completed its Flyway migrations, restore the demo quiz data from the custom-format PostgreSQL dump.

Copy the dump file into the PostgreSQL Pod:

```bash
kubectl cp ./demo-data.dump indienglish/postgres-0:/tmp/demo-data.dump \
  -n indienglish
```

Restore the data:

```bash
kubectl exec -n indienglish postgres-0 -- \
  pg_restore --data-only --no-owner --no-privileges \
  -U indienglish_app -d indienglish /tmp/demo-data.dump
```

The dump contains quiz-related table data but does not contain the database schema. Flyway is responsible for schema initialization.

**Note:** Restore the dump into an appropriately initialized database. Repeatedly restoring the same data may result in duplicate records or constraint violations.

## 7. Deploy Frontend

Apply the frontend manifest:

```bash
kubectl apply -f frontend/
```

Wait for the Deployment to become ready:

```bash
kubectl rollout status deployment/indienglish-frontend -n indienglish
```

## 8. Access the Application

Expose the frontend through its NodePort Service using Minikube:

```bash
minikube service frontend -n indienglish --url
```

Open the returned URL in your browser.

**Note:** When using the Docker driver on Windows, keep the terminal running while accessing the generated URL. Minikube maintains a tunnel for the Service.

## 9. Configure Ingress

Enable the NGINX Ingress Controller Minikube addon:

```bash
minikube addons enable ingress --profile=indienglish-local
```

Wait until the Ingress Controller is ready:

```bash
kubectl get pods -n ingress-nginx
```

Apply the Ingress manifest:

```bash
kubectl apply -f ingress/
```

Check the Ingress resource:

```bash
kubectl get ingress -n indienglish
```

The Ingress routes incoming HTTP requests to the frontend Service. The frontend Nginx server handles API requests under `/api/` and proxies them to the backend Service.

To access the application through the Ingress Controller, obtain a local URL:

```bash
minikube service ingress-nginx-controller -n ingress-nginx --url
```

Open the returned URL in your browser.

**Note:** When using the Docker driver on Windows, keep the terminal running while accessing the generated URL. Minikube maintains a tunnel to the Ingress Controller Service.

The frontend Service remains `NodePort` in the local configuration, allowing direct access to the frontend as well as access through Ingress. In a production deployment, it can be changed to `ClusterIP`, with external traffic entering through the Ingress Controller.

## 10. Inspect Kubernetes Resources

List the application Pods:

```bash
kubectl get pods -n indienglish
```

List Services:

```bash
kubectl get svc -n indienglish
```

Inspect persistent storage:

```bash
kubectl get pvc,pv
```

View backend logs:

```bash
kubectl logs deployment/indienglish-backend -n indienglish
```

View frontend logs:

```bash
kubectl logs deployment/indienglish-frontend -n indienglish
```

Check the Ingress Controller:

```bash
kubectl get pods -n ingress-nginx
kubectl logs deployment/ingress-nginx-controller -n ingress-nginx
```

## 11. Stop Minikube

Stop the cluster when it is not needed:

```bash
minikube stop --profile=indienglish-local
```

Stopping Minikube preserves the cluster configuration and persistent data.

To resume working:

```bash
minikube start --profile=indienglish-local
```

---

## Directory Structure

```text
k8s/
├── backend/
│   ├── deployment.yaml
│   ├── service.yaml
│   └── configmap.yaml
├── frontend/
│   ├── deployment.yaml
│   └── service.yaml
├── ingress/
│   └── ingress.yaml
└── postgres/
    ├── postgres-headless-service.yaml
    ├── postgres-service.yaml
    └── postgres-statefulset.yaml
```
