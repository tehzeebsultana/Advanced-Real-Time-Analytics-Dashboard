
def check_alert(metric):
    if metric > 80:
        return "ALERT: High metric detected"
    return "Normal"
