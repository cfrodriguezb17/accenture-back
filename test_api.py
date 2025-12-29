import requests
import json

BASE_URL = "http://localhost:8080/api/v1/franquicias"

def print_response(response, description):
    print(f"--- {description} ---")
    print(f"Status Code: {response.status_code}")
    try:
        print(f"Response: {json.dumps(response.json(), indent=2)}")
    except ValueError:
        print("Response: No JSON content")
    print("\n")

def test_api():
    # --- HAPPY PATH ---
    print("=== HAPPY PATH TESTS ===")
    
    # 1. Crear Franquicia
    print("1. Crear Franquicia...")
    payload_franquicia = {"nombre": "Franquicia Test"}
    response_franquicia = requests.post(BASE_URL, json=payload_franquicia)
    print_response(response_franquicia, "Crear Franquicia")
    
    if response_franquicia.status_code != 200:
        print("Error creating franquicia. Aborting happy path.")
        return

    franquicia_id = response_franquicia.json().get("id")

    # 2. Crear Sucursal
    print("2. Crear Sucursal...")
    payload_sucursal = {"nombre": "Sucursal Centro"}
    url_sucursal = f"{BASE_URL}/{franquicia_id}/sucursales"
    response_sucursal = requests.post(url_sucursal, json=payload_sucursal)
    print_response(response_sucursal, "Crear Sucursal")
    
    if response_sucursal.status_code != 200:
         print("Error creating sucursal. Aborting happy path.")
         return

    sucursal_id = response_sucursal.json().get("id")

    # 3. Crear Producto 1 (Stock 100)
    print("3. Crear Producto 1...")
    payload_producto1 = {"nombre": "Producto A", "stock": 100}
    url_producto = f"{BASE_URL}/sucursales/{sucursal_id}/productos"
    response_producto1 = requests.post(url_producto, json=payload_producto1)
    print_response(response_producto1, "Crear Producto 1")
    
    if response_producto1.status_code != 200:
         print("Error creating producto 1. Aborting happy path.")
         return
         
    producto1_id = response_producto1.json().get("id")

    # 4. Crear Producto 2 (Stock 200) - Should be the max
    print("4. Crear Producto 2 (Mayor Stock)...")
    payload_producto2 = {"nombre": "Producto B", "stock": 200}
    response_producto2 = requests.post(url_producto, json=payload_producto2)
    print_response(response_producto2, "Crear Producto 2")

    # 5. Obtener Reporte Max Stock
    print("5. Obtener Reporte Max Stock...")
    url_reporte = f"{BASE_URL}/{franquicia_id}/reporte-max-stock"
    response_reporte = requests.get(url_reporte)
    print_response(response_reporte, "Reporte Max Stock")

    # 6. Modificar Stock de Producto 1
    print("6. Modificar Stock Producto 1...")
    payload_stock = {"stock": 300}
    url_stock = f"{BASE_URL}/productos/{producto1_id}/stock"
    response_stock = requests.patch(url_stock, json=payload_stock)
    print_response(response_stock, "Modificar Stock")

    # 7. Eliminar Producto
    print("7. Eliminar Producto 1...")
    url_delete = f"{BASE_URL}/productos/{producto1_id}"
    response_delete = requests.delete(url_delete)
    print_response(response_delete, "Eliminar Producto")

    # --- ERROR HANDLING TESTS ---
    print("\n=== ERROR HANDLING TESTS (EXPECTING 404) ===")
    
    # 8. Error: Crear Sucursal - Franquicia No Encontrada
    print("8. Error: Crear Sucursal (Franquicia inexistente)...")
    url_sucursal_error = f"{BASE_URL}/99999/sucursales"
    response_sucursal_error = requests.post(url_sucursal_error, json={"nombre": "Sucursal Error"})
    print_response(response_sucursal_error, "Error Crear Sucursal (404 Expected)")

    # 9. Error: Crear Producto - Sucursal No Encontrada
    print("9. Error: Crear Producto (Sucursal inexistente)...")
    url_producto_error = f"{BASE_URL}/sucursales/99999/productos"
    response_producto_error = requests.post(url_producto_error, json={"nombre": "Producto Error", "stock": 10})
    print_response(response_producto_error, "Error Crear Producto (404 Expected)")

    # 10. Error: Modificar Stock - Producto No Encontrado
    print("10. Error: Modificar Stock (Producto inexistente)...")
    url_stock_error = f"{BASE_URL}/productos/99999/stock"
    response_stock_error = requests.patch(url_stock_error, json={"stock": 50})
    print_response(response_stock_error, "Error Modificar Stock (404 Expected)")

if __name__ == "__main__":
    try:
        test_api()
    except requests.exceptions.ConnectionError:
        print("Error: Could not connect to the server. Make sure the application is running on port 8080.")
