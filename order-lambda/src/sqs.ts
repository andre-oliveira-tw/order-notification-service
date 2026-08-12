import { SendMessageCommand, SQSClient } from "@aws-sdk/client-sqs";
import { OrderRequest } from "./schema";

const client = new SQSClient({
    endpoint: process.env.SQS_ENDPOINT,
});

const QUEUE_URL = process.env.QUEUE_URL;
if (!QUEUE_URL) throw new Error('Missing env var: QUEUE_URL');

export async function publishOrder(request: OrderRequest) {
    await client.send(new SendMessageCommand({
        QueueUrl: QUEUE_URL,
        MessageBody: JSON.stringify(request),
    }));
}