
import streamlit as st

st.set_page_config(page_title="Minha Página", page_icon="💻")

# Página inicial
st.title("Minha Página")
st.write("Olá! Seja bem-vindo à minha página.")

st.header("Um pouco sobre mim")

st.write("""
Meu nome é Enzo Alexandre.
Sou estudante do curso Técnico em Informática no IFMS.
Gosto de mexer com computadores e aprender coisas novas.
No meu tempo livre, gosto de jogar videogame.
Também gosto de acompanhar o UFC e as lutas.
""")

st.image(
    "https://images.unsplash.com/photo-1516321318423-f06f85e504b3",
    caption="Tecnologia",
    width=400
)

# Formação
st.header("Minha formação")

st.write("Curso: Técnico em Informática")
st.write("Instituição: IFMS - Campus Ponta Porã")
st.write("Semestre: 6º semestre")

st.write("Disciplinas que mais gosto:")
st.write("- Programação")
st.write("- Banco de Dados")
st.write("- Desenvolvimento Web")

# Habilidades e hobbies
st.header("Minhas habilidades")

st.write("Minhas habilidades:")
st.write("- Facilidade para aprender")
st.write("- Trabalho em equipe")
st.write("- Conhecimentos em programação")

st.write("Coisas que gosto de fazer:")
st.write("- Jogar videogame")
st.write("- Assistir lutas do UFC")
st.write("- Mexer com tecnologia")

st.write("""
Na informática, gostaria de trabalhar com programação
e desenvolvimento de sistemas, pois acho interessante
criar programas e aprender como eles funcionam.
""")

# Formulário do visitante
st.header("Conheça o visitante")

nome = st.text_input("Qual é o seu nome?")
idade = st.number_input("Qual é a sua idade?", min_value=0, max_value=120, step=1)

curso = st.selectbox(
    "Qual curso você gostaria de fazer?",
    ["Informática", "Agricultura", "Medicina", "Engenharia", "Outro"]
)

mensagem = st.text_area("Deixe uma mensagem:")

# Mostra as informações preenchidas
if st.button("Exibir informações"):
    st.subheader("Dados do visitante")
    st.write("Nome:", nome)
    st.write("Idade:", idade)
    st.write("Curso escolhido:", curso)
    st.write("Mensagem:", mensagem)

    if idade >= 18:
        st.write("Você é maior de idade.")
    else:
        st.write("Você é menor de idade.")

# Calculadora
st.header("Calculadora")

# Recebe os dois números
numero1 = st.number_input("Digite o primeiro número:", key="numero1")
numero2 = st.number_input("Digite o segundo número:", key="numero2")

operacao = st.selectbox(
    "Escolha a operação:",
    ["Adição", "Subtração", "Multiplicação", "Divisão"]
)

# Faz a operação escolhida
if st.button("Calcular"):
    if operacao == "Adição":
        resultado = numero1 + numero2
        st.write("Resultado:", resultado)

    elif operacao == "Subtração":
        resultado = numero1 - numero2
        st.write("Resultado:", resultado)

    elif operacao == "Multiplicação":
        resultado = numero1 * numero2
        st.write("Resultado:", resultado)

    elif operacao == "Divisão":
        if numero2 != 0:
            resultado = numero1 / numero2
            st.write("Resultado:", resultado)
        else:
            st.error("Não é possível dividir por zero!")
