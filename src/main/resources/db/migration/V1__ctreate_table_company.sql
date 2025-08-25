CREATE TABLE IF NOT EXISTS public.company
(
    id_company bigserial NOT NULL,
    name_company character varying COLLATE pg_catalog."default" NOT NULL,
    description_company character varying COLLATE pg_catalog."default",
    activity_company boolean NOT NULL,
    reliability_company character varying COLLATE pg_catalog."default" NOT NULL,
    link_to_vk_company character varying COLLATE pg_catalog."default",
    link_to_the_website_company character varying COLLATE pg_catalog."default",
    status_company character varying COLLATE pg_catalog."default" NOT NULL,
    ogrn_company character varying COLLATE pg_catalog."default" NOT NULL,
    tin_company character varying COLLATE pg_catalog."default" NOT NULL,
    pkp_company character varying COLLATE pg_catalog."default" NOT NULL,
    okpo_company character varying COLLATE pg_catalog."default" NOT NULL,
    legal_address_company character varying COLLATE pg_catalog."default" NOT NULL,
    CONSTRAINT company_pkey PRIMARY KEY (id_company)
)