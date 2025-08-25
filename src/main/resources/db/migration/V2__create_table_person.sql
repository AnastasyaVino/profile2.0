CREATE TABLE IF NOT EXISTS public.contact_person
(
    id_contact_person bigserial NOT NULL,
    name_person character varying COLLATE pg_catalog."default" NOT NULL,
    lastname_person character varying COLLATE pg_catalog."default" NOT NULL,
    patronymic_person character varying COLLATE pg_catalog."default",
    direction_person character varying COLLATE pg_catalog."default" NOT NULL,
    phone_person character varying COLLATE pg_catalog."default" NOT NULL,
    CONSTRAINT contact_person_pkey PRIMARY KEY (id_contact_person)
)