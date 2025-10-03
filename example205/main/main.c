#include <stdio.h>
#include "driver\gpio.h"
#include "freeRTOS\freeRTOS.h"
#include "freeRTOS\task.h"

#define LED GPIO_NUM_8

void app_main(void)
{
    gpio_set_direction(LED, GPIO_MODE_DEF_OUTPUT);
    while(1)
    {
        gpio_set_level(LED, 1);
        vTaskDelay(100);
        gpio_set_level(LED, 0);
        vTaskDelay(100);
    }
}
