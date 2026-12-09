
import streamlit as st

st.title("Meu Site Pessoal")

st.write("Bem-vindo ao meu site!")

st.header("Sobre mim")

st.write("Meu nome é Enzo.")
st.write("Sou estudante de Técnico em Informática no IFMS.")
st.write("Gosto de tecnologia, programação e aprender coisas novas.")

st.header("Meus Hobbies")

st.write("1. Jogar videogame")
st.write("2. Assistir UFC")
st.write("3. Estudar programação")

st.header("Minha imagem")

st.write("Esta é minha página pessoal!")

st.header("Interatividade")

nome = st.text_input("Qual é o seu nome?")

if nome:
    st.write("Olá,", nome)

st.header("Verificar idade")

idade = st.number_input("Digite sua idade:", min_value=0, max_value=120)

if st.button("Verificar idade"):
    if idade >= 18:
        st.success("Você é maior de idade!")
    else:
        st.warning("Você é menor de idade!")

st.header("Entre em contato")

mensagem = st.text_area("Digite sua mensagem:")

if st.button("Enviar mensagem"):
    if mensagem:
        st.success("Mensagem registrada na página!")
        st.write("Mensagem:", mensagem)
    else:
        st.warning("Digite uma mensagem antes de enviar.")
