
import streamlit as st

# Página inicial
st.title("Meu Portfólio Pessoal")
st.write("Bem-vindo ao meu portfólio! Conheça um pouco sobre mim.")

# Sobre mim
st.header("Sobre mim")

st.write("Meu nome é Enzo.")
st.write("Sou estudante do curso Técnico em Informática no IFMS.")
st.write("Sou uma pessoa que gosta de aprender coisas novas.")
st.write("Tenho interesse por tecnologia e programação.")
st.write("Gosto de videogames, UFC e artes marciais.")

# Imagem relacionada à tecnologia
st.header("Minha imagem")
st.image("https://images.unsplash.com/photo-1516321318423-f06f85e504b3", width=400)

# Formação acadêmica
st.header("Minha formação")

st.write("Curso: Técnico em Informática")
st.write("Instituição: Instituto Federal de Mato Grosso do Sul (IFMS)")
st.write("Semestre: 6º semestre")

st.subheader("Disciplinas que mais gosto")
st.write("- Programação")
st.write("- Banco de Dados")
st.write("- Desenvolvimento Web")

# Habilidades e interesses
st.header("Minhas habilidades")

st.write("- Facilidade para aprender")
st.write("- Trabalho em equipe")
st.write("- Conhecimentos em programação")

st.subheader("Meus hobbies")

st.write("- Jogar videogame")
st.write("- Assistir UFC")
st.write("- Aprender sobre tecnologia")

st.subheader("Área da informática que gostaria de trabalhar")

st.write("Tenho interesse em trabalhar com desenvolvimento de sistemas e programação, criando aplicações e soluções utilizando tecnologia.")

# Formulário interativo
st.header("Conheça o visitante")

nome = st.text_input("Qual é o seu nome?")

idade = st.number_input("Qual é a sua idade?", min_value=0, max_value=120)

curso = st.selectbox(
    "Qual curso você tem interesse?",
    ["Informática", "Agricultura", "Medicina", "Engenharia", "Outro"]
)

mensagem = st.text_area("Deixe uma mensagem:")

# Exibe as informações do visitante
if st.button("Exibir informações"):
    st.subheader("Informações do visitante")

    st.write("Nome:", nome)
    st.write("Idade:", idade)
    st.write("Curso de interesse:", curso)
    st.write("Mensagem:", mensagem)

    if idade >= 18:
        st.success("O visitante é maior de idade!")
    else:
        st.warning("O visitante é menor de idade!")

# Calculadora
st.header("Calculadora")

# Recebe os dois números
numero1 = st.number_input("Digite o primeiro número:", key="numero1")
numero2 = st.number_input("Digite o segundo número:", key="numero2")

# Escolhe a operação matemática
operacao = st.selectbox(
    "Escolha uma operação:",
    ["Adição", "Subtração", "Multiplicação", "Divisão"]
)

# Realiza o cálculo escolhido
if st.button("Calcular"):

    if operacao == "Adição":
        resultado = numero1 + numero2
        st.success("Resultado: " + str(resultado))

    elif operacao == "Subtração":
        resultado = numero1 - numero2
        st.success("Resultado: " + str(resultado))

    elif operacao == "Multiplicação":
        resultado = numero1 * numero2
        st.success("Resultado: " + str(resultado))

    elif operacao == "Divisão":
        if numero2 != 0:
            resultado = numero1 / numero2
            st.success("Resultado: " + str(resultado))
        else:
            st.error("Não é possível dividir por zero!")
