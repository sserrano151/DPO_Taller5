package uniandes.dpoo.hamburguesas.mundo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Un producto ajustado es un producto para el cual el cliente solicitó alguna modificación.
 */
public class ProductoAjustado implements Producto
{
    /**
     * El producto base que el cliente sobre el cual el cliente quiere hacer ajustes
     */
    private ProductoMenu productoBase;

    /**
     * La lista de ingrediente que el usuario quiere agregar. El mismo ingrediente puede aparecer varias veces.
     */
    private ArrayList<Ingrediente> agregados;

    /**
     * La lista de ingrediente que el usuario quiere eliminar.
     */
    private ArrayList<Ingrediente> eliminados;

    /**
     * Construye un nuevo producto ajustado a partir del producto base y sin modificaciones
     * @param productoBase El producto base que se va a ajustar
     */
    public ProductoAjustado( ProductoMenu productoBase )
    {
        this.productoBase = productoBase;
        agregados = new ArrayList<Ingrediente>( );
        eliminados = new ArrayList<Ingrediente>( );
    }

    @Override
    public String getNombre( )
    {
        return productoBase.getNombre( );
    }

    /**
     * Agrega un ingrediente adicional al producto ajustado.
     * Retorna true si se agregó correctamente.
     * Lanza NullPointerException si el ingrediente es nulo.
     */
    public boolean agregarIngrediente( Ingrediente ingrediente )
    {
        if( ingrediente == null )
        {
            throw new NullPointerException( "El ingrediente no puede ser nulo." );
        }
        agregados.add( ingrediente );
        return true;
    }

    /**
     * Marca un ingrediente como eliminado del producto.
     * También lo quita de la lista de agregados si estaba ahí.
     * Retorna true si se registró la eliminación.
     * Lanza NullPointerException si el nombre es nulo.
     */
    public boolean removerIngrediente( String nombreIngrediente )
    {
        if( nombreIngrediente == null )
        {
            throw new NullPointerException( "El nombre del ingrediente no puede ser nulo." );
        }

        Ingrediente removido = null;

        Iterator<Ingrediente> it = agregados.iterator( );
        while( it.hasNext( ) )
        {
            Ingrediente actual = it.next( );
            if( actual.getNombre( ).equals( nombreIngrediente ) )
            {
                removido = actual;
                it.remove( );
                break;
            }
        }

        if( removido == null )
        {
            removido = new Ingrediente( nombreIngrediente, 0 );
        }

        eliminados.add( removido );
        return true;
    }

    /**
     * Retorna los ingredientes agregados actuales (copia defensiva).
     */
    public List<Ingrediente> getIngredientesAgregados( )
    {
        return new ArrayList<Ingrediente>( agregados );
    }

    /**
     * Retorna los ingredientes eliminados actuales (copia defensiva).
     */
    public List<Ingrediente> getIngredientesEliminados( )
    {
        return new ArrayList<Ingrediente>( eliminados );
    }

    /**
     * Retorna el precio del producto ajustado, que debe ser igual al del producto base,
     * sumándole el precio de los ingredientes adicionales.
     * Quitar ingredientes NO descuenta precio.
     */
    @Override
    public int getPrecio( )
    {
        int precio = productoBase.getPrecio( );
        for( Ingrediente ing : agregados )
        {
            precio += ing.getCostoAdicional( );
        }
        return precio;
    }

    /**
     * Genera el texto que debe aparecer en la factura.
     * Incluye:
     *  - el nombre del producto base,
     *  - cada ingrediente agregado con su costo,
     *  - cada ingrediente eliminado,
     *  - el precio final.
     */
    @Override
    public String generarTextoFactura( )
    {
        StringBuilder sb = new StringBuilder( );

        sb.append( getNombre( ) ).append( "\n" );

        for( Ingrediente ing : agregados )
        {
            sb.append( "    +" ).append( ing.getNombre( ) ).append( "\n" );
            sb.append( "                " ).append( ing.getCostoAdicional( ) ).append( "\n" );
        }

        for( Ingrediente ing : eliminados )
        {
            sb.append( "    -" ).append( ing.getNombre( ) ).append( "\n" );
        }

        sb.append( "            " ).append( getPrecio( ) ).append( "\n" );

        return sb.toString( );
    }
}
