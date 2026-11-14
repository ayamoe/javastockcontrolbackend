package com.example.stockcontrol.service.products.handler;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.entity.product.Item;
import com.example.stockcontrol.entity.product.assetitem.Printer;
import com.example.stockcontrol.entity.product.assetitem.ProductEntity;

import com.example.stockcontrol.dto.responsedto.products.ResponsePrinter;
import com.example.stockcontrol.dto.responsedto.products.ResponseItem;

import com.example.stockcontrol.dto.resquestdto.products.ProductRequest;
import com.example.stockcontrol.dto.resquestdto.products.RequestPrinter;

import com.example.stockcontrol.repository.products.PrinterRepository;

@Service
public class PrinterHandler implements ProductHandler<RequestPrinter, Printer, ResponsePrinter> {

    private final PrinterRepository printerRepository;
    private final ItemResponseMapper itemResponseMapper;

    public PrinterHandler(
            PrinterRepository printerRepository,
            ItemResponseMapper itemResponseMapper) {

        this.printerRepository = printerRepository;
        this.itemResponseMapper = itemResponseMapper;
    }

    @Override
    public String getType() {
        return "PRINTER";
    }

    @Override
    public ResponsePrinter toResponse(Printer printer) {

        Item item = printer.getItem();

        ResponseItem responseItem = itemResponseMapper.toResponse(item);

        return new ResponsePrinter(
                responseItem,
                printer.getAssetId(),
                printer.getPrintTechnology(),
                printer.getPrinterType(),
                printer.getColorType(),
                printer.getConnectivity(),
                printer.getInkModel(),
                printer.getPageCount()
        );
    }

    @Override
    public ResponsePrinter saveProduct(Item item, ProductRequest productRequest) {

        RequestPrinter request = (RequestPrinter) productRequest;

        Printer printer = new Printer();

        printer.setAssetId(request.assetId());
        printer.setPrintTechnology(request.printTechnology());
        printer.setPrinterType(request.printerType());
        printer.setColorType(request.colorType());
        printer.setConnectivity(request.connectivity());
        printer.setInkModel(request.inkModel());
        printer.setPageCount(request.pageCount());
        printer.setItem(item);

        return toResponse(printerRepository.save(printer));
    }

    @Override
    public Page<Object> readProduct(Pageable pageable) {

        return printerRepository.findAll(pageable)
                .map(printer -> (Object) toResponse(printer));
    }

    @Override
    public ResponsePrinter updateProduct(
            Item item,
            ProductRequest productRequest,
            ProductEntity entity) {

        RequestPrinter request = (RequestPrinter) productRequest;

        Printer printer = (Printer) entity;

        printer.setItem(item);
        printer.setAssetId(request.assetId());
        printer.setPrintTechnology(request.printTechnology());
        printer.setPrinterType(request.printerType());
        printer.setColorType(request.colorType());
        printer.setConnectivity(request.connectivity());
        printer.setInkModel(request.inkModel());
        printer.setPageCount(request.pageCount());

        return toResponse(printerRepository.save(printer));
    }

    @Override
    public Object findById(Integer id) {

        return printerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Printer is not found"));
    }

    @Override
    public void deleteProduct(Integer id) {

        if (!printerRepository.existsById(id)) {
            throw new RuntimeException("Printer is not found");
        }

        printerRepository.deleteById(id);
    }
}
