#include <stdio.h>
#include "driver/gpio.h"
#include "esp_timer.h"

#define LED_GPIO GPIO_NUM_21   // đổi sang GPIO21

// Hàm callback cho timer
void toggle_led(void* arg) {
    static int state = 0;
    state = !state;
    gpio_set_level(LED_GPIO, state);
}

void app_main(void) {
    // Cấu hình GPIO làm output
    gpio_reset_pin(LED_GPIO);
    gpio_set_direction(LED_GPIO, GPIO_MODE_OUTPUT);

    // Cấu hình timer
    const esp_timer_create_args_t periodic_timer_args = {
        .callback = &toggle_led,
        .arg = NULL,
        .dispatch_method = ESP_TIMER_TASK,
        .name = "led_timer"
    };

    esp_timer_handle_t periodic_timer;
    esp_timer_create(&periodic_timer_args, &periodic_timer);

    // Bắt đầu timer, chu kỳ = 1.000.000 µs = 1s
    esp_timer_start_periodic(periodic_timer, 1000000);
}
