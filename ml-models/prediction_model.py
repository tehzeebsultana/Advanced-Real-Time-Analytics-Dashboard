
import pandas as pd
from sklearn.linear_model import LinearRegression

# Sample prediction model
def predict(values):
    model = LinearRegression()
    X = [[i] for i in range(len(values))]
    model.fit(X, values)
    return model.predict([[len(values)+1]])
