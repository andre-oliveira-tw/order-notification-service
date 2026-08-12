import { z } from "zod";

export const orderSchema = z.object({
    customerId: z.string().trim().min(1, { message: "Required" })
});

export type OrderRequest = z.infer<typeof orderSchema>;