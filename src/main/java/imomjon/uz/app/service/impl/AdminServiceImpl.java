package imomjon.uz.app.service.impl;

import imomjon.uz.app.component.*;
import imomjon.uz.app.modules.base.BaseEntity;
import imomjon.uz.app.modules.dtos.req.CategoryReq;
import imomjon.uz.app.modules.dtos.req.DiningTableReq;
import imomjon.uz.app.modules.dtos.req.ProductReq;
import imomjon.uz.app.modules.dtos.req.ReservedReq;
import imomjon.uz.app.modules.dtos.res.*;
import imomjon.uz.app.modules.entity.*;
import imomjon.uz.app.modules.entity.enums.TableStatus;
import imomjon.uz.app.modules.repo.*;
import imomjon.uz.app.service.interfaces.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {
    private final CategoryRepository categoryRepository;
    private final AttachmentRepository attachmentRepository;
    private final CategoryMapper categoryMapper;
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final DiningTableRepository diningTableRepository;
    private final DiningTableMapper diningTableMapper;
    private final ReservationRepository reservationRepository;
    private final ReservedMapper reservedMapper;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final OrderMapper orderMapper;
    private final OrderItemMapper orderItemMapper;

    @Override
    public CategoryRes save(CategoryReq categoryReq) {
        try {
            Attachment attachment = Attachment.builder()
                    .content(categoryReq.getImage().getBytes())
                    .build();
            Attachment save = attachmentRepository.save(attachment);
            Category category = Category.builder()
                    .name(categoryReq.getName())
                    .image(save)
                    .build();
            Category saved = categoryRepository.save(category);
            return categoryMapper.toCategoryRes(saved);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ProductRes> getProduct(String categoryId) {
        long id = Long.parseLong(categoryId);
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"))
                .getProducts().stream().filter(BaseEntity::getActive).map(product -> new ProductRes(product.getId(), product.getName(), product.getPrice(), product.getImage().getId())
                ).toList();
    }

    @Override
    public ProductRes saveProduct(ProductReq productReq, String categoryId) {
        try {
            Attachment build = Attachment.builder()
                    .content(productReq.getImage().getBytes())
                    .build();
            Attachment savedAttachment = attachmentRepository.save(build);
            Product build1 = Product.builder()
                    .name(productReq.getName())
                    .price(productReq.getPrice())
                    .image(savedAttachment)
                    .category(categoryRepository.findById(Long.parseLong(categoryId)).orElseThrow(() -> new RuntimeException("Category not found")))
                    .build();
            Product saved = productRepository.save(build1);
            return productMapper.toProductRes(saved);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ProductRes deleteProduct(String productId) {
        long id = Long.parseLong(productId);
        Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
        product.setActive(false);
        productRepository.save(product);
        return productMapper.toProductRes(product);
    }

    @Override
    @Transactional
    public ProductRes updateProduct(String productId, ProductReq productReq) {
        Product product = productRepository.findById(Long.parseLong(productId))
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (productReq.getName() != null) {
            product.setName(productReq.getName());
        }
        if (productReq.getPrice() != null) {
            product.setPrice(productReq.getPrice());
        }

        if (productReq.getImage() != null && !productReq.getImage().isEmpty()) {
            Attachment newImage = handleImageUpload(productReq.getImage());
            Attachment oldImage = product.getImage();
            if (oldImage != null) {
                attachmentRepository.delete(oldImage);
            }
            product.setImage(newImage);
        }

        return productMapper.toProductRes(productRepository.save(product));
    }


    @Override
    @Transactional
    public CategoryRes updateCategory(String categoryId, CategoryReq categoryReq) {
        Category category = categoryRepository.findById(Long.parseLong(categoryId))
                .orElseThrow(() -> new RuntimeException("Category not found"));

        if (categoryReq.getName() != null) {
            category.setName(categoryReq.getName());
        }

        if (categoryReq.getImage() != null && !categoryReq.getImage().isEmpty()) {
            Attachment newImage = handleImageUpload(categoryReq.getImage());
            Attachment oldImage = category.getImage();
            if (oldImage != null) {
                attachmentRepository.delete(oldImage);
            }
            category.setImage(newImage);
        }

        return categoryMapper.toCategoryRes(categoryRepository.save(category));
    }

    @Override
    public DiningTableRes createTable(DiningTableReq diningTableReq) {
        DiningTable saved = diningTableRepository.save(new DiningTable(diningTableReq.getName(), diningTableReq.getCapacity(), TableStatus.EMPTY));
        return diningTableMapper.toDiningTableRes(saved);
    }

    @Override
    public List<DiningTableRes> getTable() {
        List<DiningTable> allByActive = diningTableRepository.findAllByActive(true);
        return diningTableMapper.toDiningTableResList(allByActive);
    }

    @Override
    public DiningTableRes updateTable(String id, DiningTableReq diningTableReq) {
        DiningTable tableNotFound = diningTableRepository.findById(Long.parseLong(id)).orElseThrow(() -> new RuntimeException("Table not found"));
        if (diningTableReq.getName() != null) {
            tableNotFound.setName(diningTableReq.getName());
        }
        if (diningTableReq.getCapacity() != null) {
            tableNotFound.setCapacity(diningTableReq.getCapacity());
        }
        return diningTableMapper.toDiningTableRes(diningTableRepository.save(tableNotFound));
    }

    @Override
    public DiningTableRes deleteTable(String id) {
        DiningTable tableNotFound = diningTableRepository.findById(Long.parseLong(id)).orElseThrow(() -> new RuntimeException("Table not found"));
        tableNotFound.setActive(false);
        return diningTableMapper.toDiningTableRes(diningTableRepository.save(tableNotFound));
    }

    @Override
    public ReservedRes reservedCreate(String tableId, ReservedReq reservedReq) {
        DiningTable tableNotFound = diningTableRepository.findById(Long.parseLong(tableId)).orElseThrow(() -> new RuntimeException("Table not found"));
        tableNotFound.setTableStatus(TableStatus.RESERVED);
        Reservation save = reservationRepository.save(new Reservation(LocalDateTime.parse(reservedReq.getReservationAt()), reservedReq.getReservedBy(), reservedReq.getNotes(), tableNotFound));
        return null;
    }

    @Override
    public List<ReservedRes> getReserved(String tableId) {
        List<Reservation> reservations = reservationRepository.findAllByTableIdAndActiveOrderByReservationAtAsc(Long.parseLong(tableId), true);
        return reservedMapper.toReservedRes(reservations);
    }

    @Transactional(readOnly = true)
    @Override
    public OrderRes getOrder(String tableId) {
        Long id = Long.valueOf(tableId);

        DiningTable table = diningTableRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Table not found"));
        Order order = Optional.ofNullable(orderRepository.findByDiningTableIdAndPaid(id, false))
                .orElseThrow(() -> new RuntimeException("Order not found for this table"));
        List<OrderItemRes> orderItemRes =
                orderItemMapper.goOrderItems(orderItemRepository.findAllByOrderId(order.getId()),order.getId());
        Long total = orderItemRes.stream().mapToLong(OrderItemRes::getTotalPrice).sum();
        return new OrderRes(
                order.getId(),
                order.getPaid(),
                table.getName(),
                total,
                orderItemRes
        );
    }

    @Override
    public void orderPay(String tableId) {
        Order byDiningTableIdAndPaid = orderRepository.findByDiningTableIdAndPaid(Long.parseLong(tableId), false);
        if (byDiningTableIdAndPaid == null) {
            throw new RuntimeException("Order not found");
        }
        byDiningTableIdAndPaid.setPaid(true);
        orderRepository.save(byDiningTableIdAndPaid);
    }

    @Transactional
    @Override
    public OrderRes createOrder(String tableId) {
        DiningTable tableNotFound = diningTableRepository.findById(Long.parseLong(tableId)).orElseThrow(() -> new RuntimeException("Table not found"));
        tableNotFound.setTableStatus(TableStatus.OCCUPIED);
        DiningTable save = diningTableRepository.save(tableNotFound);
        Order saved = orderRepository.save(new Order(false, save));
        List<OrderItem> allByOrderId = orderItemRepository.findAllByOrderId(saved.getId());
        List<OrderItemRes> items = orderItemMapper.goOrderItems(allByOrderId, saved.getId());
        Long total = items.stream().mapToLong(OrderItemRes::getTotalPrice).sum();
        return orderMapper.toOrderRes(saved, total, items);
    }

    @Override
    public DiningTableRes getTable(String tableId) {
        DiningTable tableNotFound = diningTableRepository.findById(Long.parseLong(tableId)).orElseThrow(() -> new RuntimeException("Table not found"));
        return diningTableMapper.toDiningTableRes(tableNotFound);
    }


    private Attachment handleImageUpload(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return null;
        }
        try {
            Attachment build = Attachment.builder()
                    .content(file.getBytes())
                    .build();
            return attachmentRepository.save(build);
        } catch (IOException e) {
            throw new RuntimeException("Image upload error", e);
        }
    }
}