class Solution:
    def carFleet(self, target: int, position: List[int], speed: List[int]) -> int:
        
        cars = list(zip(position, speed))

        cars.sort(reverse=True)

        fleet = [cars[0]]

        for pos, spd in cars[1:]:

            fleet_t = (target - fleet[-1][0]) / fleet[-1][1]
            curr_t = (target - pos) / spd

            # if curr_t <= fleet_t:
            #     fleet.pop()

            if curr_t > fleet_t:
                fleet.append((pos, spd))

        return len(fleet)
