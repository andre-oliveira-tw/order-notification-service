import { APIGatewayProxyEvent, APIGatewayProxyResult } from 'aws-lambda';
import { publishOrder } from './sqs';
import { orderSchema } from './schema';

export async function handler(event: APIGatewayProxyEvent): Promise<APIGatewayProxyResult> {
    let body: unknown;

    try {
        body = JSON.parse(event.body ?? '{}');
    } catch {
        return { statusCode: 400, body: JSON.stringify({ error: 'Invalid JSON' }) };
    }

    const result = orderSchema.safeParse(body);

    if (!result.success) {
        return {
            statusCode: 400,
            body: JSON.stringify({ errors: result.error.issues }),
        }
    }

    await publishOrder(result.data);

    return {
        statusCode: 202,
        body: JSON.stringify({ message: 'Order received'}),
    };
}