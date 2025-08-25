CREATE TABLE IF NOT EXISTS public.products
(
    id_products bigserial NOT NULL,
    name_products character varying COLLATE pg_catalog."default" NOT NULL,
    CONSTRAINT products_pkey PRIMARY KEY (id_products)
)