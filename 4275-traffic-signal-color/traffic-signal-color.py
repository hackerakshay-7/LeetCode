class Solution:
    def trafficSignal(self, timer: int) -> str:
        if timer ==0 :
            return "Green"
        elif timer > 90 or timer <30 :
             return "Invalid"
        elif timer == 30 :
            return "Orange"
        else: return "Red"
